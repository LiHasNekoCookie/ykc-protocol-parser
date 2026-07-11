package io.github.lihasnekocookie.common;

/**
 * 帧类型码枚举
 * 充电桩定义的帧类型码为奇数，运营平台定义的帧类型码为偶数
 */
public enum FrameType {
    // 注册心跳帧 (6.x)
    LOGIN_AUTH((byte) 0x01, "充电桩登录认证", true),
    LOGIN_AUTH_RESP((byte) 0x02, "登录认证应答", false),
    HEARTBEAT((byte) 0x03, "充电桩心跳包", true),
    HEARTBEAT_RESP((byte) 0x04, "心跳包应答", false),
    FEE_MODEL_VERIFY_REQ((byte) 0x05, "计费模型验证请求", true),
    FEE_MODEL_VERIFY_RESP((byte) 0x06, "计费模型验证请求应答", false),
    FEE_MODEL_REQ((byte) 0x09, "充电桩计费模型请求", true),
    FEE_MODEL_RESP((byte) 0x0A, "计费模型请求应答", false),

    // 实时数据帧 (7.x)
    READ_REALTIME((byte) 0x12, "读取实时监测数据", false),
    UPLOAD_REALTIME((byte) 0x13, "上传实时监测数据", true),
    CHARGE_HANDSHAKE((byte) 0x15, "充电握手", true),
    PARAM_CONFIG((byte) 0x17, "参数配置", true),
    CHARGE_END((byte) 0x19, "充电结束", true),
    ERROR_FRAME((byte) 0x1B, "错误报文", true),
    BMS_ABORT((byte) 0x1D, "充电阶段 BMS 中止", true),
    CHARGER_ABORT((byte) 0x21, "充电阶段充电机中止", true),
    BMS_CHARGER_OUTPUT((byte) 0x23, "充电过程 BMS 需求与充电机输出", true),
    BMS_INFO((byte) 0x25, "充电过程 BMS 信息", true),

    // 运营交互帧 (8.x)
    APPLY_START_CHARGE((byte) 0xA5, "充电桩主动申请启动充电", true),
    CONFIRM_START_CHARGE((byte) 0xA6, "运营平台确认启动充电", false),
    REMOTE_START_RESP((byte) 0xA7, "远程启机命令回复", true),
    REMOTE_START((byte) 0xA8, "运营平台远程控制启机", false),
    REMOTE_STOP_RESP((byte) 0x35, "远程停机命令回复", true),
    REMOTE_STOP((byte) 0x36, "运营平台远程停机", false),
    TRANSACTION_RECORD((byte) 0x3D, "交易记录", true),
    TRANSACTION_CONFIRM((byte) 0x40, "交易记录确认", false),
    BALANCE_UPDATE_RESP((byte) 0x41, "余额更新应答", true),
    REMOTE_BALANCE_UPDATE((byte) 0x42, "远程账户余额更新", false),
    CARD_SYNC_RESP((byte) 0x43, "卡数据同步应答", true),
    OFFLINE_CARD_SYNC((byte) 0x44, "离线卡数据同步", false),
    CARD_CLEAR_RESP((byte) 0x45, "离线卡数据清除应答", true),
    OFFLINE_CARD_CLEAR((byte) 0x46, "离线卡数据清除", false),
    CARD_QUERY_RESP((byte) 0x47, "离线卡数据查询应答", true),
    OFFLINE_CARD_QUERY((byte) 0x48, "离线卡数据查询", false),
    VIN_REPORT((byte) 0xA9, "充电桩上报 vin 码", true),
    VIN_REPORT_RESP((byte) 0xAA, "充电桩上报 vin 码回复", false),
    FAULT_REPORT((byte) 0x50, "设备故障上送", true),
    FAULT_CONFIRM((byte) 0x49, "设备故障上送回复确认", false),
    FAULT_RESET((byte) 0x4B, "设备故障复位上送", true),
    FAULT_RESET_CONFIRM((byte) 0x4A, "设备故障复位上送回复确认", false),
    TRANSACTION_CALL_RESP((byte) 0x4C, "交易记录召唤确认", true),
    TRANSACTION_CALL((byte) 0x4D, "交易记录召唤", false),
    CHARGER_READY_RESP((byte) 0x4E, "充电机启动完成应答", false),
    CHARGER_READY((byte) 0x4F, "充电机启动完成", true),
    POWER_MODIFY_RESP((byte) 0x51, "功率修改应答", true),
    POWER_MODIFY((byte) 0x52, "功率修改", false),
    TIME_SYNC_RESP((byte) 0x55, "对时设置应答", true),
    TIME_SYNC((byte) 0x56, "对时设置", false),
    FEE_MODEL_RESULT((byte) 0x57, "计费模型应答", true),
    FEE_MODEL_SET((byte) 0x58, "计费模型设置", false),
    MAX_POWER_RESP((byte) 0x59, "默认最大功率下发应答", true),
    MAX_POWER_SET((byte) 0x60, "默认最大功率下发", false),
    QRCODE_RESP((byte) 0x5A, "二维码设置应答", true),
    QRCODE_SET((byte) 0x5B, "二维码设置", false),
    PLATFORM_CONN_RESP((byte) 0x5C, "平台连接设置应答", true),
    PLATFORM_CONN((byte) 0x5D, "平台连接设置", false),
    PARAM_RESP((byte) 0x5E, "参数设置应答", true),
    PARAM_SET((byte) 0x5F, "参数设置", false),
    LOCK_DATA((byte) 0x61, "地锁数据上送", true),
    LOCK_CONTROL((byte) 0x62, "遥控地锁升锁与降锁命令", false),
    LOCK_RETURN((byte) 0x63, "充电桩返回数据", true),
    REBOOT_RESP((byte) 0x91, "远程重启应答", true),
    REBOOT((byte) 0x92, "远程重启", false),
    UPGRADE_RESP((byte) 0x93, "远程更新应答", true),
    UPGRADE((byte) 0x94, "远程更新", false),
    KEY_UPDATE_RESP((byte) 0x95, "密钥更新应答", true),
    KEY_UPDATE((byte) 0x96, "密钥更新", false),
    LOG_RESP((byte) 0x97, "日志召唤应答", true),
    LOG_CMD((byte) 0x98, "日志召唤", false),

    // 并充模式帧 (12.x)
    PARALLEL_APPLY((byte) 0xA1, "充电桩主动申请并充充电", true),
    PARALLEL_CONFIRM((byte) 0xA2, "运营平台确认并充启动充电", false),
    PARALLEL_RESP((byte) 0xA3, "远程并充启机命令回复", true),
    PARALLEL_START((byte) 0xA4, "运营平台远程控制并充启机", false);

    private final byte code;
    private final String name;
    private final boolean ascend; // 充电桩 -> 运营平台

    FrameType(byte code, String name, boolean ascend) {
        this.code = code;
        this.name = name;
        this.ascend = ascend;
    }

    /**
     * 根据字节码获取枚举
     */
    public static FrameType fromCode(byte code) {
        for (FrameType ft : values()) {
            if (ft.code == code) {
                return ft;
            }
        }
        return null;
    }

    public byte getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isUpstream() {
        return ascend;
    }
}
