package io.github.lihasnekocookie.protocol;

import io.github.lihasnekocookie.common.FrameType;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.EncryptFlag;
import io.github.lihasnekocookie.protocol.parser.*;
import io.github.lihasnekocookie.protocol.util.Cp56Time2aUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * APDU 应用层数据单元解析器
 * 帧结构:
 * 起始标志  数据长度  序列号域  发送时间    加密标志  帧类型标志  消息体      帧校验域
 * 1字节     2字节     2字节     7字节      1字节     1字节       N字节       2字节
 */
public class ApduFrame {

    private final byte[] rawFrame;         // 完整原始帧
    private byte startFlag;               // 0x68
    private int dataLength;               // 数据长度(序列号+时间+加密+类型+消息体)
    private int seqNum;                    // 序列号
    private byte[] sendTime;               // 发送时间 CP56Time2a (7字节)
    private byte encryptFlag;              // 加密标志 0x00不加密 0x01 AES
    private FrameType frameType;           // 帧类型
    private byte[] body;                   // 消息体原始字节
    private short crc;                     // CRC校验值

    public ApduFrame(byte[] rawFrame) {
        this.rawFrame = rawFrame;
        parse(rawFrame);
    }

    private static String hex(byte b) {
        return String.format("%02X", b & 0xFF);
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < Math.min(bytes.length, 80); i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(String.format("0x%02X", bytes[i] & 0xFF));
        }
        if (bytes.length > 80) {
            sb.append(", ...");
        }
        return sb.toString();
    }


    private void parse(byte[] frame) {
        if (frame == null || frame.length < 16) {
            throw new IllegalArgumentException("报文太短，无法解析");
        }

        // 起始标志
        this.startFlag = frame[0];
        if (this.startFlag != (byte) 0x68) {
            throw new IllegalArgumentException("起始标志错误: 0x" + hex(this.startFlag) + " (期望 0x68)");
        }

        // 数据长度 (大端序, 协议约定 = 序列号+时间+加密+类型+消息体)
        int declaredLen = ((frame[1] & 0xFF) << 8) | (frame[2] & 0xFF);

        // 序列号域 (大端序)
        this.seqNum = ((frame[3] & 0xFF) << 8) | (frame[4] & 0xFF);

        // 发送时间 CP56Time2a (7字节, offset 5-11)
        this.sendTime = new byte[7];
        System.arraycopy(frame, 5, this.sendTime, 0, 7);

        // 加密标志 (offset 12)
        this.encryptFlag = frame[12];

        // 帧类型标志 (offset 13)
        byte typeCode = frame[13];
        this.frameType = FrameType.fromCode(typeCode);
        if (this.frameType == null) {
            throw new IllegalArgumentException("未知的帧类型码: 0x" + hex(typeCode));
        }

        // 消息体: 头 14 字节(起始1+长度2+序列号2+时间7+加密1+类型1)，末尾 2 字节为 CRC。
        int bodyLen = frame.length - 16;
        this.body = new byte[bodyLen];
        System.arraycopy(frame, 14, this.body, 0, bodyLen);

        // 数据长度按实际解析结果回填
        this.dataLength = bodyLen + 11;

        // CRC校验
        int crcStart = frame.length - 2;
        this.crc = (short) (((frame[crcStart + 1] & 0xFF) << 8) | (frame[crcStart] & 0xFF));

        // 若报文自带 dataLength 与实际不符给出提示
        if (declaredLen != this.dataLength) {
            System.err.println("警告: 报文 dataLength 字段值(" + declaredLen + ")与帧实际长度推导值(" + this.dataLength
                    + ")不一致，已按帧实际长度解析。");
        }
    }

    /**
     * 获取解析后的消息体字段列表
     */
    public List<ParseItem> parseBody() {
        if (body == null || body.length == 0) {
            List<ParseItem> empty = new ArrayList<>();
            empty.add(new ParseItem("消息体", "(空)"));
            return empty;
        }

        switch (frameType) {
            case LOGIN_AUTH:
                return LoginAuthParser.parse(body);
            case LOGIN_AUTH_RESP:
                return LoginAuthRespParser.parse(body);
            case HEARTBEAT:
                return HeartbeatParser.parse(body);
            case HEARTBEAT_RESP:
                return HeartbeatRespParser.parse(body);
            case FEE_MODEL_VERIFY_REQ:
                return FeeModelVerifyReqParser.parse(body);
            case FEE_MODEL_VERIFY_RESP:
                return FeeModelVerifyRespParser.parse(body);
            case FEE_MODEL_REQ:
                return FeeModelReqParser.parse(body);
            case FEE_MODEL_RESP:
                return FeeModelRespParser.parse(body);
            case UPLOAD_REALTIME:
                return UploadRealtimeParser.parse(body);
            case READ_REALTIME:
                return ReadRealtimeParser.parse(body);
            case CHARGE_HANDSHAKE:
                return ChargeHandshakeParser.parse(body);
            case PARAM_CONFIG:
                return ParamConfigParser.parse(body);
            case CHARGE_END:
                return ChargeEndParser.parse(body);
            case ERROR_FRAME:
                return ErrorFrameParser.parse(body);
            case BMS_ABORT:
                return BmsAbortParser.parse(body);
            case CHARGER_ABORT:
                return ChargerAbortParser.parse(body);
            case BMS_CHARGER_OUTPUT:
                return BmsChargerOutputParser.parse(body);
            case BMS_INFO:
                return BmsInfoParser.parse(body);
            case APPLY_START_CHARGE:
                return ApplyStartChargeParser.parse(body);
            case REMOTE_START:
                return RemoteStartParser.parse(body);
            case CONFIRM_START_CHARGE:
                return ConfirmStartParser.parse(body);
            case REMOTE_STOP:
                return RemoteStopParser.parse(body);
            case REMOTE_STOP_RESP:
                return RemoteStopRespParser.parse(body);
            case REMOTE_START_RESP:
                return RemoteStartRespParser.parse(body);
            case TRANSACTION_RECORD:
                return TransactionRecordParser.parse(body);
            case TRANSACTION_CONFIRM:
                return TransactionConfirmParser.parse(body);
            case REMOTE_BALANCE_UPDATE:
                return RemoteBalanceUpdateParser.parse(body);
            case BALANCE_UPDATE_RESP:
                return BalanceUpdateRespParser.parse(body);
            case OFFLINE_CARD_SYNC:
                return OfflineCardSyncParser.parse(body);
            case CARD_SYNC_RESP:
                return CardSyncRespParser.parse(body);
            case OFFLINE_CARD_CLEAR:
                return OfflineCardClearParser.parse(body);
            case CARD_CLEAR_RESP:
                return CardClearRespParser.parse(body);
            case OFFLINE_CARD_QUERY:
                return OfflineCardQueryParser.parse(body);
            case CARD_QUERY_RESP:
                return CardQueryRespParser.parse(body);
            case VIN_REPORT:
                return VinReportParser.parse(body);
            case VIN_REPORT_RESP:
                return VinReportRespParser.parse(body);
            case FAULT_REPORT:
                return FaultReportParser.parse(body);
            case FAULT_CONFIRM:
                return FaultConfirmParser.parse(body);
            case FAULT_RESET:
                return FaultResetParser.parse(body);
            case FAULT_RESET_CONFIRM:
                return FaultResetConfirmParser.parse(body);
            case TRANSACTION_CALL:
                return TransactionCallParser.parse(body);
            case TRANSACTION_CALL_RESP:
                return TransactionCallRespParser.parse(body);
            case CHARGER_READY:
                return ChargerReadyParser.parse(body);
            case CHARGER_READY_RESP:
                return ChargerReadyRespParser.parse(body);
            case POWER_MODIFY:
                return PowerModifyParser.parse(body);
            case POWER_MODIFY_RESP:
                return PowerModifyRespParser.parse(body);
            case TIME_SYNC:
                return TimeSyncParser.parse(body);
            case TIME_SYNC_RESP:
                return TimeSyncRespParser.parse(body);
            case FEE_MODEL_SET:
                return FeeModelSetParser.parse(body);
            case FEE_MODEL_RESULT:
                return FeeModelResultParser.parse(body);
            case MAX_POWER_SET:
                return MaxPowerSetParser.parse(body);
            case MAX_POWER_RESP:
                return MaxPowerRespParser.parse(body);
            case QRCODE_SET:
                return QrcodeSetParser.parse(body);
            case QRCODE_RESP:
                return QrcodeRespParser.parse(body);
            case PLATFORM_CONN:
                return PlatformConnParser.parse(body);
            case PLATFORM_CONN_RESP:
                return PlatformConnRespParser.parse(body);
            case PARAM_SET:
                return ParamSetParser.parse(body);
            case PARAM_RESP:
                return ParamRespParser.parse(body);
            case LOCK_DATA:
                return LockDataParser.parse(body);
            case LOCK_CONTROL:
                return LockControlParser.parse(body);
            case LOCK_RETURN:
                return LockReturnParser.parse(body);
            case REBOOT:
                return RebootParser.parse(body);
            case REBOOT_RESP:
                return RebootRespParser.parse(body);
            case UPGRADE:
                return UpgradeParser.parse(body);
            case UPGRADE_RESP:
                return UpgradeRespParser.parse(body);
            case LOG_CMD:
                return LogCmdParser.parse(body);
            case LOG_RESP:
                return LogRespParser.parse(body);
            case PARALLEL_APPLY:
                return ParallelApplyParser.parse(body);
            case PARALLEL_CONFIRM:
                return ParallelConfirmParser.parse(body);
            case PARALLEL_START:
                return ParallelStartParser.parse(body);
            case PARALLEL_RESP:
                return ParallelRespParser.parse(body);
            default:
                List<ParseItem> items = new ArrayList<>();
                items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
                return items;
        }
    }

    public byte getStartFlag() {
        return startFlag;
    }

    public int getDataLength() {
        return dataLength;
    }

    public int getSeqNum() {
        return seqNum;
    }

    public byte[] getSendTime() {
        return sendTime;
    }

    public byte getEncryptFlag() {
        return encryptFlag;
    }

    public FrameType getFrameType() {
        return frameType;
    }

    public byte[] getBody() {
        return body;
    }

    public short getCrc() {
        return crc;
    }

    public byte[] getRawFrame() {
        return rawFrame;
    }

    /**
     * 获取帧头信息摘要
     */
    public ParseItem getHeaderSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("起始标志: 0x%02X | ", startFlag & 0xFF));
        sb.append(String.format("数据长度: %d | ", dataLength));
        sb.append(String.format("序列号: %d | ", seqNum));
        sb.append(String.format("发送时间: %s | ", Cp56Time2aUtil.format(sendTime, 0)));
        sb.append(String.format("加密标志: 0x%02X (%s) | ", encryptFlag & 0xFF, EncryptFlag.describe(encryptFlag)));
        sb.append(String.format("帧类型: 0x%02X (%s)", frameType.getCode() & 0xFF, frameType.getName()));
        return new ParseItem("帧头", sb.toString());
    }

    /**
     * 获取CRC摘要
     */
    public ParseItem getCrcSummary() {
        boolean valid = io.github.lihasnekocookie.common.CrcUtil.verifyCrc(rawFrame);
        return new ParseItem("CRC校验", String.format("0x%04X (%s)", crc & 0xFFFF, valid ? "通过" : "失败"));
    }

}
