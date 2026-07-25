package io.github.lihasnekocookie.protocol.enums;

/**
 * 充电停止原因代码表
 */
public enum ChargeStopReason implements CodeEnum {

    // ============================================================
    // 充电完成
    // ============================================================
    COMPLETE_APP_REMOTE(0x40, "结束充电，APP远程停止"),
    COMPLETE_SOC_FULL(0x41, "结束充电，SOC达到100%"),
    COMPLETE_ENERGY(0x42, "结束充电，充电电量满足设定条件"),
    COMPLETE_AMOUNT(0x43, "结束充电，充电金额满足设定条件"),
    COMPLETE_DURATION(0x44, "结束充电，充电时间满足设定条件"),
    COMPLETE_MANUAL(0x45, "结束充电，手动停止充电"),

    // ============================================================
    // 充电启动失败
    // ============================================================
    START_FAIL_CONTROL_FAULT(0x4A, "充电启动失败，充电桩控制系统故障(需要重启或自动恢复)"),
    START_FAIL_GUIDE_OFF(0x4B, "充电启动失败，控制导引断开"),
    START_FAIL_BREAKER_TRIP(0x4C, "充电启动失败，断路器跳位"),
    START_FAIL_METER_COMM(0x4D, "充电启动失败，电表通信中断"),
    START_FAIL_BALANCE(0x4E, "充电启动失败，余额不足"),
    START_FAIL_MODULE_FAULT(0x4F, "充电启动失败，充电模块故障"),
    START_FAIL_ESTOP(0x50, "充电启动失败，急停开入"),
    START_FAIL_SPD(0x51, "充电启动失败，防雷器异常"),
    START_FAIL_BMS_NOT_READY(0x52, "充电启动失败，BMS未就绪"),
    START_FAIL_OVERTEMP(0x53, "充电启动失败，温度异常"),
    START_FAIL_BATTERY_REVERSE(0x54, "充电启动失败，电池反接故障"),
    START_FAIL_LOCK_FAULT(0x55, "充电启动失败，电子锁异常"),
    START_FAIL_CLOSE_FAIL(0x56, "充电启动失败，合闸失败"),
    START_FAIL_INSULATION(0x57, "充电启动失败，绝缘异常"),
    START_FAIL_RESERVED_58(0x58, "充电启动失败（预留）"),
    START_FAIL_BHM_TIMEOUT(0x59, "充电启动失败，接收BMS握手报文BHM超时"),
    START_FAIL_BRM_TIMEOUT(0x5A, "充电启动失败，接收BMS和车辆的辨识报文超时BRM"),
    START_FAIL_BCP_TIMEOUT(0x5B, "充电启动失败，接收电池充电参数报文超时BCP"),
    START_FAIL_BRO_TIMEOUT(0x5C, "充电启动失败，接收BMS完成充电准备报文超时BRO AA"),
    START_FAIL_BCS_TIMEOUT(0x5D, "充电启动失败，接收电池充电总状态报文超时BCS"),
    START_FAIL_BCL_TIMEOUT(0x5E, "充电启动失败，接收电池充电要求报文超时BCL"),
    START_FAIL_BSM_TIMEOUT(0x5F, "充电启动失败，接收电池状态信息报文超时BSM"),
    START_FAIL_GB2015_BHM_VOLT(0x60, "充电启动失败，GB2015电池在BHM阶段有电压不允许充电"),
    START_FAIL_GB2015_VOLT_GAP(0x61, "充电启动失败，GB2015辨识阶段在BRO_AA时候电池实际电压与BCP报文电池电压差距大于5%"),
    START_FAIL_GB2015_BRO_PRE(0x62, "充电启动失败，B2015充电机在预充电阶段从BRO_AA变成BRO_00状态"),
    START_FAIL_HOST_CFG_TIMEOUT(0x63, "充电启动失败，接收主机配置报文超时"),
    START_FAIL_CHARGER_NOT_READY(0x64, "充电启动失败，充电机未准备就绪，未回CRO AA(对应老国标)"),

    // ============================================================
    // 充电异常中止
    // ============================================================
    ABORT_SYSTEM_LOCK(0x6A, "充电异常中止，系统闭锁"),
    ABORT_GUIDE_OFF(0x6B, "充电异常中止，导引断开"),
    ABORT_BREAKER_TRIP(0x6C, "充电异常中止，断路器跳位"),
    ABORT_METER_COMM(0x6D, "充电异常中止，电表通信中断"),
    ABORT_BALANCE(0x6E, "充电异常中止，余额不足"),
    ABORT_AC_PROTECT(0x6F, "充电异常中止，交流保护动作"),
    ABORT_DC_PROTECT(0x70, "充电异常中止，直流保护动作"),
    ABORT_MODULE_FAULT(0x71, "充电异常中止，充电模块故障"),
    ABORT_ESTOP(0x72, "充电异常中止，急停开入"),
    ABORT_SPD(0x73, "充电异常中止，防雷器异常"),
    ABORT_OVERTEMP(0x74, "充电异常中止，温度异常"),
    ABORT_OUTPUT_FAULT(0x75, "充电异常中止，输出异常"),
    ABORT_NO_CURRENT(0x76, "充电异常中止，充电无流"),
    ABORT_LOCK_FAULT(0x77, "充电异常中止，电子锁异常"),
    ABORT_RESERVED_78(0x78, "充电异常中止（预留）"),
    ABORT_TOTAL_VOLT(0x79, "充电异常中止，总充电电压异常"),
    ABORT_TOTAL_CURRENT(0x7A, "充电异常中止，总充电电流异常"),
    ABORT_CELL_VOLT(0x7B, "充电异常中止，单体充电电压异常"),
    ABORT_BATTERY_OVERTEMP(0x7C, "充电异常中止，电池组过温"),
    ABORT_MAX_CELL_VOLT(0x7D, "充电异常中止，最高单体充电电压异常"),
    ABORT_MAX_BATTERY_OVERTEMP(0x7E, "充电异常中止，最高电池组过温"),
    ABORT_BMV_CELL_VOLT(0x7F, "充电异常中止，BMV单体充电电压异常"),
    ABORT_BMT_OVERTEMP(0x80, "充电异常中止，BMT电池组过温"),
    ABORT_BATTERY_STATUS(0x81, "充电异常中止，电池状态异常停止充电"),
    ABORT_CAR_FORBID(0x82, "充电异常中止，车辆发报文禁止充电"),
    ABORT_POWER_OFF(0x83, "充电异常中止，充电桩断电"),
    ABORT_BCS_TIMEOUT(0x84, "充电异常中止，接收电池充电总状态报文超时"),
    ABORT_BCL_TIMEOUT(0x85, "充电异常中止，接收电池充电要求报文超时"),
    ABORT_BSM_TIMEOUT(0x86, "充电异常中止，接收电池状态信息报文超时"),
    ABORT_BST_TIMEOUT(0x87, "充电异常中止，接收BMS中止充电报文超时"),
    ABORT_BSD_TIMEOUT(0x88, "充电异常中止，接收BMS充电统计报文超时"),
    ABORT_CCS_TIMEOUT(0x89, "充电异常中止，接收对侧CCS报文超时"),
    ABORT_CHARGEABLE_LOW(0x8A, "充电异常中止，可充电量余额不足"),
    ABORT_SOC_REACHED(0x8B, "充电异常中止，达到设定SOC"),

    // ============================================================
    // 未知原因停止
    // ============================================================
    UNKNOWN(0x90, "未知原因停止");

    private final int code;
    private final String desc;

    ChargeStopReason(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static ChargeStopReason fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    /**
     * 根据代码返回停止原因描述。
     * 命中枚举常量时返回其描述；命中预留区间时返回对应类别的预留描述；其余返回未知。
     */
    public static String describe(int code) {
        ChargeStopReason e = fromCode(code);
        if (e != null) {
            return e.desc;
        }
        if (code >= 0x46 && code <= 0x49) {
            return "充电完成，其他方式（预留）";
        }
        if (code >= 0x65 && code <= 0x69) {
            return "充电启动失败，其他原因（预留）";
        }
        if (code >= 0x8C && code <= 0x8F) {
            return "充电异常中止，其他原因（预留）";
        }
        return "未知(0x" + Integer.toHexString(code) + ")";
    }

    @Override
    public int getCode() {
        return code;
    }

    @Override
    public String getDesc() {
        return desc;
    }
}
