package io.github.lihasnekocookie.protocol.enums;

/**
 * 设备故障代码表（故障类型/失败原因）
 * <p>
 * 依据最新设备故障代码表整理，按类别分为：车故障、车桩交互故障、桩/平台故障、桩故障、自定义。
 * 编码表中标注“预留”的区间按所属类别兜底返回“（预留）”描述；自定义区间(0x0440~0xFFFF)返回“自定义故障”。
 */
public enum FaultCode implements CodeEnum {

    // ============================================================
    // 车故障 (0x0001~0x0035，0x0036~0x008F 预留)
    // ============================================================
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
    BEM_TIMEOUT(0x000C, "BEM充电错误报文超时"),
    BMS_VOLT_RANGE(0x000D, "BMS需求电压过低/过高"),
    BMS_INSULATION(0x000E, "BMS绝缘故障"),
    BMS_OVERHEAT(0x0010, "BMS元件过温"),
    BMS_OVERVOLT(0x0011, "BMS电压过高"),
    BMS_PRECHARGE_MISMATCH(0x0012, "BMS预充电压不匹配"),
    BMS_OTHER(0x0013, "BMS其他故障"),
    BATTERY_OVERCURRENT(0x0014, "动力蓄电池充电过流"),
    BATTERY_OVERTEMP(0x0015, "动力蓄电池温度过高"),
    BATTERY_INSULATION(0x0016, "动力蓄电池绝缘故障"),
    BATTERY_CONNECTOR(0x0017, "动力蓄电池连接器故障"),
    BATTERY_REVERSE(0x0018, "电池反接"),
    BATTERY_UNDERVOLT(0x0019, "电池欠压"),
    BATTERY_VOLTAGE_ERR(0x001A, "电池电压异常"),
    CRO_TIMEOUT(0x001B, "CRO充电机输出就绪超时"),
    CCS_TIMEOUT(0x001C, "CCS充电机状态报文超时"),
    CST_TIMEOUT(0x001D, "CST充电机终止充电报文超时"),
    CSD_TIMEOUT(0x001E, "CSD充电统计数据报文超时"),
    VEHICLE_CURRENT_MISMATCH(0x001F, "车辆电流不匹配"),
    BMS_ABNORMAL_STOP(0x0020, "BMS异常停止"),
    BMS_VOLT_ERR(0x0021, "BMS需求电压异常"),
    PRECHARGE_VOLT_LOW(0x0022, "预充电电池电压过低"),
    VEHICLE_ACTIVE_STOP(0x0023, "车辆主动停止"),
    MAX_CHARGE_VOLT_LOW(0x0024, "最高允许充电电压过低"),
    BST_INSULATION(0x0025, "BST绝缘故障"),
    BST_CONNECTOR_OVERTEMP(0x0026, "BST输出连接器过温"),
    BST_BMS_ELEMENT(0x0027, "BST-BMS元件故障"),
    BST_CONNECTOR(0x0028, "BST连接器故障"),
    BST_BATTERY_OVERTEMP(0x0029, "BST电池组温度过高"),
    BST_HV_RELAY(0x002A, "BST高压继电器故障"),
    BST_DETECT2(0x002B, "BST检测点2故障"),
    BST_OTHER(0x002C, "BST其他故障"),
    BST_OVERCURRENT(0x002D, "BST电流过大"),
    BST_VOLT_ERR(0x002E, "BST电压异常"),
    BSM_CELL_OVERVOLT(0x002F, "BSM单体电池电压过压"),
    BSM_CELL_UNDERVOLT(0x0030, "BSM单体电池电压过低"),
    BSM_OVERCURRENT(0x0031, "BSM充电过电流"),
    BSM_BATTERY_OVERTEMP(0x0032, "BSM电池温度过高"),
    BSM_INSULATION_ERR(0x0033, "BSM电池绝缘状态异常"),
    BSM_CONNECTOR_ERR(0x0034, "BSM连接器连接状态异常"),
    BCL_MODE_ERR(0x0035, "BCL充电模式异常"),

    // ============================================================
    // 车桩交互故障 (0x0090~0x00AE，0x00AF~0x01AF 预留)
    // ============================================================
    VOLT_BCP_MISMATCH(0x0090, "电池电压与BCP上送值不符"),
    INSULATION_VOLT_ERR(0x0091, "绝缘检查中电池电压异常"),
    BMS_COMM_TIMEOUT(0x0092, "BMS通信超时"),
    PRECHARGE_K1K2(0x0093, "预充电K1K2位置异常"),
    PRECHARGE_K5K6(0x0094, "预充电K5K6位置异常"),
    VOLT_LOW_OR_MISMATCH(0x0095, "电池电压过低或与上送值不符"),
    MAX_VOLT_LT_MIN_OUT(0x0096, "电池最高允许充电电压小于充电机最小输出电压"),
    INS_PRE_OUT_GT_10V(0x0097, "绝缘监测前直流输出接触器外侧电压≥10V（绝缘前外部有正压）"),
    INS_PRE_OUT_LT_N10V(0x0098, "绝缘监测前直流输出接触器外侧电压≤-10V（绝缘前外部有负压）"),
    PRE_OUT_VOLT_DIFF_5PCT(0x0099, "启动充电前直流输出接触器外侧电压与通信报文电池电压相差＞±5%"),
    PRE_OUT_VOLT_LT_MIN(0x009A, "启动充电前直流输出接触器外侧电压小于充电机最小输出电压"),
    PRE_OUT_VOLT_GT_MAX(0x009B, "启动充电前直流输出接触器外侧电压大于充电机最大输出电压"),
    BAT_VOLT_GT_MAX(0x009C, "电池端电压大于电池最高允许充电电压"),
    BRM_DATA_ERR(0x009D, "BRM报文数据项异常（报文数据长度错误，BMS通信协议版本号错误，其他数据错误）"),
    BAT_POLAR_REVERSE(0x009E, "电池极性反接故障"),
    BRO_AA_TIMEOUT(0x009F, "BRO报文（0xAA）接收超时（AA->00也算接收AA超时）"),
    BSM_RECV_TIMEOUT(0x00A0, "BSM报文接收超时"),
    BMS_PROTO_VER_MISMATCH(0x00A1, "BMS通信协议版本不匹配"),
    PILE_PAUSE_TIMEOUT(0x00A2, "充电桩充电中暂停超时"),
    SOC_TOO_HIGH(0x00A3, "动力蓄电池SOC过高"),
    SOC_TOO_LOW(0x00A4, "动力蓄电池SOC过低"),
    BATTERY_OVERCURRENT2(0x00A5, "动力蓄电池过电流"),
    BATTERY_INSULATION2(0x00A6, "动力蓄电池绝缘状态异常"),
    CONNECTOR_STATE_ERR(0x00A7, "连接器连接状态异常"),
    NO_VALID_CURRENT(0x00A8, "充电无有效电流"),
    HV_RELAY_FAULT(0x00A9, "高压继电器故障"),
    DETECT2_VOLT_ERR(0x00AA, "检测点2电压检测故障"),
    BMS_CURR_HIGH(0x00AB, "BMS检测电流过大"),
    BMS_VOLT_ERR2(0x00AC, "BMS检测电压异常"),
    CHARGER_VOLT_ERR(0x00AD, "充电机检测电压异常"),
    CHARGER_CURR_MISMATCH(0x00AE, "充电机检测电流不匹配"),

    // ============================================================
    // 桩/平台故障 (0x01B0~0x01B4，0x01B5~0x02BF 预留)
    // ============================================================
    BILL_UPLOAD_FAIL(0x01B0, "账单上送失败"),
    BILL_UPLOAD_TIMEOUT(0x01B1, "账单上送超时"),
    TIME_SYNC_FAIL(0x01B2, "对时失败"),
    VIN_VERIFY_TIMEOUT(0x01B3, "VIN验证超时"),
    BACKEND_COMM_ERR(0x01B4, "后台通讯异常"),

    // ============================================================
    // 桩故障 (0x02C0~0x0334，0x0335~0x043F 预留)
    // ============================================================
    SELF_CHECK_TIMEOUT(0x02C0, "设备自检超时故障"),
    OFFLINE(0x02C1, "离线故障"),
    CABINET_DOOR_OPEN(0x02C2, "柜门被打开故障（非检修状态）"),
    ESTOP_PRESSED(0x02C3, "急停按键被按下故障"),
    GUN_NOT_PARKED(0x02C4, "充电枪未归位告警"),
    CARD_READER_ERR(0x02C5, "读卡器异常故障"),
    METER_COMM_ERR(0x02C6, "电表通讯故障故障"),
    METER_DATA_ERR(0x02C7, "电表数据异常故障"),
    OUT_CONTACTOR_WELD(0x02C8, "输出接触器粘连故障"),
    CHARGER_OVERTEMP(0x02C9, "充电设备过温告警"),
    INTERFACE_OVERTEMP(0x02CA, "充电接口过温告警"),
    INTERFACE_LOCK_ERR(0x02CB, "充电接口电子锁故障"),
    WATER_LOG(0x02CC, "水浸故障"),
    CHARGER_INNER_COMM(0x02CD, "充电设备内部通讯故障"),
    CHARGE_CONNECT_ERR(0x02CE, "充电连接故障"),
    GUN_HEAD_ERR(0x02CF, "枪口异常故障"),
    PARKING_LOCK_FAULT(0x02D0, "车位锁故障"),
    PARKING_LOCK_BAT_LOW(0x02D1, "车位锁电池耗尽故障"),
    PARKING_LOCK_FAIL(0x02D2, "车位锁落锁失败故障"),
    REMOTE_POWER_ALLOC_FAIL(0x02D3, "执行远程功率分配策略失败告警"),
    AC_CONTACTOR_FAULT(0x02D4, "交流接触器故障"),
    GUN_PLUG_COUNT(0x02D5, "枪头插拔次数告警"),
    START_CHARGE_TIMEOUT(0x02D6, "启动充电超时故障"),
    START_ACK_FAIL(0x02D7, "启动完成应答失败故障"),
    GUIDE_BOARD_COMM(0x02D8, "导引板通讯故障"),
    LAMP_BOARD_COMM(0x02D9, "灯板通讯故障"),
    OUT_SHORT(0x02DA, "输出短路故障"),
    ARRESTER_FAULT(0x02DB, "避雷器故障"),
    SMOKE(0x02DC, "烟雾故障"),
    RECORD_FULL(0x02DD, "交易记录已满告警"),
    INPUT_POWER_FAULT(0x02DE, "输入电源故障（过压、过流、欠压，跳闸）"),
    AC_BREAKER_FAULT(0x02DF, "交流断路器故障"),
    DETECT_POINT_VOLT_ERR(0x02E0, "检测点电压检测故障"),
    INPUT_PHASE_LOSS(0x02E1, "输入缺相告警"),
    GROUND_FAULT(0x02E2, "地线故障"),
    AC_SURGE_FAULT(0x02E3, "交流防雷故障"),
    THREE_PHASE_UNBALANCE(0x02E4, "三相不平衡告警"),
    VEHICLE_OCCUPY_TIMEOUT(0x02E5, "车辆占位超时告警"),
    SYS_FAN_FAULT(0x02E6, "系统风扇故障"),
    MODULE_FAN_FAULT(0x02E7, "模块风扇故障"),
    MODULE_COMM_ERR(0x02E8, "模块通讯故障"),
    MODULE_ADDR_CONFLICT(0x02E9, "电源模块地址冲突故障"),
    MODULE_FAULT(0x02EA, "电源模块故障"),
    MODULE_OVERTEMP(0x02EB, "电源模块过温告警"),
    NO_IDLE_MODULE(0x02EC, "无空闲模块可用"),
    DC_CONTACTOR_FAULT(0x02ED, "直流接触器故障"),
    DC_FUSE_FAULT(0x02EE, "直流熔断器故障"),
    MID_RELAY_FAULT(0x02EF, "中间继电器故障"),
    AUX_POWER_FAULT(0x02F0, "辅助电源故障"),
    INS_DETECT_FAULT(0x02F1, "绝缘监测故障"),
    DISCHARGE_LOOP_FAULT(0x02F2, "泄放回路故障"),
    INNER_COMM_FAULT(0x02F3, "内部通讯故障"),
    CHARGER_PAUSED(0x02F4, "充电设备暂停使用"),
    SELF_CHECK_POWER_ALLOC_TIMEOUT(0x02F5, "自检功率分配超时告警"),
    BUS_WELD_FAULT(0x02F6, "母联粘连故障"),
    PRECHARGE_DONE_TIMEOUT(0x02F7, "预充完成超时故障"),
    MODULE_START_TIMEOUT(0x02F8, "模块开机超时故障"),
    POWER_CTRL_FAULT(0x02F9, "功率控制模块故障"),
    SWITCH_MODULE_FAULT(0x02FA, "开关模块故障"),
    BILLING_UNIT_COMM(0x02FB, "计费控制单元通讯故障"),
    ENV_BOARD_COMM(0x02FC, "环境监控板通讯故障"),
    AC_COMM(0x02FD, "空调通讯故障"),
    PASSIVE_OUT_BOX_COMM(0x02FE, "无源开出盒通讯故障"),
    PASSIVE_IN_BOX_COMM(0x02FF, "无源开入盒通讯故障"),
    INS_SAMPLE_BOX_COMM(0x0300, "绝缘采样盒通讯故障"),
    DC_SAMPLE_BOX_COMM(0x0301, "直流采样盒通讯故障"),
    OUT_OVERVOLT(0x0302, "输出电压过压故障"),
    OUT_OVERCURRENT(0x0303, "输出电压过流故障"),
    OUT_UNDERVOLT(0x0304, "输出电压欠压故障"),
    GROUP_CAP_OVER_LIMIT(0x0305, "桩群电容量超过额定限制故障"),
    CAR_PILE_VOLT_ERR(0x0306, "车/桩电压异常故障"),
    MODULE_PROTECT_FAULT(0x0307, "模块保护故障"),
    PRECHARGE_MODULE_FAIL(0x0308, "预充电启动模块失败"),
    OUT_CURR_GT_MAX(0x0309, "输出电流大于最高允许充电电流"),
    SYS_REBOOT(0x030A, "系统重启"),
    MONITOR_COMM_ERR(0x030B, "监控之间通信出错"),
    LCD_COMM(0x030C, "液晶屏通讯故障"),
    INS_CHECK_VOLT_UNREACHED(0x030D, "绝缘检查电池电压未达预设值"),
    SMOKE_SENSOR_FAULT(0x030E, "烟感故障"),
    AC_POWER_LOSS(0x030F, "交流失电"),
    K1K2_POS_ERR(0x0310, "K1K2位置异常"),
    MODULE_AC_OVERVOLT(0x0311, "充电模块交流过压"),
    MODULE_AC_UNDERVOLT(0x0312, "充电模块交流欠压"),
    MODULE_SHORT(0x0313, "充电模块短路故障"),
    RECTIFIER_COMM_ERR(0x0314, "整流柜通信出错"),
    INS_CHECK_MODULE_FAIL(0x0315, "绝缘检查启动模块失败"),
    DISCHARGE_TIMEOUT(0x0316, "泄放超时"),
    CHARGER_MAX_OUT_INSUFF(0x0317, "充电机最大输出能力不足"),
    PRECHARGE_VOLT_HIGH(0x0318, "预充电电池电压过高"),
    GUN_INS_FAULT(0x0319, "枪1或枪2绝缘监测故障"),
    CHARGER_OTHER_FAULT(0x031A, "充电桩其他故障"),
    SELF_CHECK_POWER_ALLOC_TIMEOUT2(0x031B, "自检功率分配超时"),
    PRECHARGE_DONE_TIMEOUT2(0x031C, "预充完成超时"),
    GROUP_CAP_OVER_LIMIT2(0x031D, "桩群电容量超过额定限制"),
    LEAKAGE_PROTECT(0x031E, "漏电保护"),
    GROUND_ALARM(0x031F, "地线报警"),
    AC_SURGE_ALARM(0x0320, "交流防雷报警"),
    OTHER_POWER_FAULT(0x0321, "其他电源故障"),
    CAR_PILE_VOLT_ERR2(0x0322, "车/桩电压异常"),
    SYSTEM_LOCK(0x0323, "系统闭锁"),
    CTRL_GUIDE_FAULT(0x0324, "控制导引故障"),
    CHARGER_TEMP_HUMID_ERR(0x0325, "充电机温湿度异常"),
    AC_IN_CONTACTOR_ERR(0x0326, "交流输入接触器拒动/误动故障"),
    DC_OUT_CONTACTOR_ERR(0x0327, "直流输出接触器拒动/误动故障"),
    DC_OUT_CONTACTOR_WELD(0x0328, "直流输出接触器粘连故障"),
    PARALLEL_CONTACTOR_ERR(0x0329, "并联接触器拒动/误动故障"),
    PARALLEL_CONTACTOR_WELD(0x032A, "并联接触器粘连故障"),
    MODULE_COMM_ALARM_PART(0x032B, "充电机模块通信告警（局部）"),
    MODULE_COMM_FAULT_ALL(0x032C, "充电机模块通信故障（全部）"),
    MODULE_FAULT_PART(0x032D, "充电机模块故障（局部）"),
    MODULE_FAULT_ALL(0x032E, "充电机模块故障（全部）"),
    DC_OUT_OVERCURRENT(0x032F, "直流输出电流过流故障"),
    DC_OUT_SHORT(0x0330, "直流输出短路故障"),
    DC_SAMPLE_UNIT_COMM(0x0331, "直流采样单元通讯故障"),
    PILE_INNER_COMM_OTHER(0x0332, "充电桩内部其他通讯故障"),
    AUX_POWER_FAULT2(0x0333, "辅助电源故障(仅直流桩使用)"),
    MODULE_BOOST_FAIL(0x0334, "模块开机升压失败");

    private final int code;
    private final String desc;

    FaultCode(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static FaultCode fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    /**
     * 根据编码返回所属类别，编码不在已定义范围内返回 null（如 0x0000 成功）
     */
    public static Category categoryOf(int code) {
        if (code >= 0x0001 && code <= 0x008F) {
            return Category.VEHICLE;
        }
        if (code >= 0x0090 && code <= 0x01AF) {
            return Category.VEHICLE_PILE;
        }
        if (code >= 0x01B0 && code <= 0x02BF) {
            return Category.PILE_PLATFORM;
        }
        if (code >= 0x02C0 && code <= 0x043F) {
            return Category.PILE;
        }
        if (code >= 0x0440) {
            return Category.CUSTOM;
        }
        return null;
    }

    public static String describe(int code) {
        FaultCode e = fromCode(code);
        if (e != null) {
            return e.desc;
        }
        Category c = categoryOf(code);
        if (c == null) {
            return "";
        }
        if (c == Category.CUSTOM) {
            return "自定义故障";
        }
        return c.getLabel() + "（预留）";
    }

    @Override
    public int getCode() {
        return code;
    }

    @Override
    public String getDesc() {
        return desc;
    }

    /**
     * 故障类别
     */
    public enum Category {
        VEHICLE("车故障"),
        VEHICLE_PILE("车桩交互故障"),
        PILE_PLATFORM("桩/平台故障"),
        PILE("桩故障"),
        CUSTOM("自定义");

        private final String label;

        Category(String label) {
            this.label = label;
        }

        public String getLabel() {
            return label;
        }
    }
}
