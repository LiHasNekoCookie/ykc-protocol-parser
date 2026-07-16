package io.github.lihasnekocookie.protocol.enums;

/**
 * 故障编码 (附录 13.2)
 * <p>
 * 用于充电机启动完成失败原因与设备故障上送故障编码，未知编码返回空串以保持原行为。
 */
public enum FaultCode implements CodeEnum {
    BMS_COMM(0x0001, "BMS通讯异常"),
    BCP_TIMEOUT(0x0002, "BCP充电参数配置报文超时"),
    BRO_READY_TIMEOUT(0x0003, "BRO充电准备就绪报文超时"),
    BCS_TIMEOUT(0x0004, "BCS电池充电状态报文超时"),
    BCL_TIMEOUT(0x0005, "BCL电池充电需求报文超时"),
    BST_TIMEOUT(0x0006, "BST中止充电报文超时"),
    BSD_TIMEOUT(0x0007, "BSD充电统计数据报文超时"),
    BSM_TIMEOUT(0x0008, "BSM动力蓄电池状态报文超时"),
    BRO_FAULT_STOP(0x0009, "BRO重大故障停止充电"),
    BHM_MISMATCH(0x000A, "BHM桩的输出能力不匹配"),
    BRM_TIMEOUT(0x000B, "BRM车辆辨识报文超时"),
    BMS_INSULATION(0x000E, "BMS绝缘故障"),
    BMS_OVERHEAT(0x0010, "BMS元件过温"),
    BATTERY_OVERCURRENT(0x0014, "动力蓄电池充电过流"),
    BATTERY_OVERTEMP(0x0015, "动力蓄电池温度过高"),
    BATTERY_INSULATION(0x0016, "动力蓄电池绝缘故障"),
    BATTERY_CONNECTOR(0x0017, "动力蓄电池连接器故障"),
    BATTERY_REVERSE(0x0018, "电池反接"),
    BATTERY_UNDERVOLT(0x0019, "电池欠压"),
    BATTERY_VOLTAGE_ERR(0x001A, "电池电压异常"),
    BATTERY_POLAR_ERR(0x009E, "电池极性反接故障"),
    SOC_TOO_HIGH(0x00A3, "动力蓄电池SOC过高"),
    SOC_TOO_LOW(0x00A4, "动力蓄电池SOC过低"),
    BATTERY_OVERCURRENT2(0x00A5, "动力蓄电池过电流"),
    BILL_UPLOAD_FAIL(0x01B0, "账单上送失败"),
    BILL_UPLOAD_TIMEOUT(0x01B1, "账单上送超时"),
    SELF_CHECK_TIMEOUT(0x02C0, "设备自检超时故障"),
    OFFLINE(0x02C1, "离线故障"),
    ESTOP_PRESSED(0x02C3, "急停按键被按下故障"),
    GUN_NOT_PARKED(0x02C4, "充电枪未归位告警"),
    CARD_READER_ERR(0x02C5, "读卡器异常故障"),
    METER_COMM_ERR(0x02C6, "电表通讯故障"),
    INTERFACE_OVERTEMP(0x02CA, "充电接口过温告警"),
    INTERFACE_LOCK_ERR(0x02CB, "充电接口电子锁故障"),
    SMOKE(0x02DC, "烟雾故障"),
    RECORD_FULL(0x02DD, "交易记录已满告警");

    private final int code;
    private final String desc;

    FaultCode(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static FaultCode fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        FaultCode e = fromCode(code);
        return e != null ? e.desc : "";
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
