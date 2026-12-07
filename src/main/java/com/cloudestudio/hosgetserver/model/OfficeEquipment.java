package com.cloudestudio.hosgetserver.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * @Class OfficeEquipment
 * @Date 2026/12/7
 * 办公设备台账实体（对应 MySQL 表 base_office_equipment）
 * 字段与前端 MatrixOrigWeb / OfficeEquipmentView.vue 保持一致
 */
@Data
@TableName("base_office_equipment")
public class OfficeEquipment implements Serializable {
    /** 设备编号，如 ITEM-001 */
    @TableId(value = "item_id", type = IdType.INPUT)
    private String itemId;
    /** 设备名称 */
    private String deviceName;
    /** 设备类型 */
    private String deviceType;
    /** 所属科室 */
    private String department;
    /** 使用时间 yyyy-MM-dd */
    private String useDate;
    /** 报废时间（台账计划值）yyyy-MM-dd */
    private String scrapDate;
    /** 在用 / 已报废 */
    private String status;
    /** 备注 */
    private String remark;
    /** 创建人（对应列 create_opreator） */
    private String createOpreator;
    /** 修改人（对应列 update_opreator） */
    private String updateOpreator;
    /** 报废人（对应列 scrap_opreator） */
    private String scrapOpreator;
    /** 实际报废时间 yyyy-MM-dd HH:mm:ss */
    private String scrapTime;
    /** 创建时间 */
    private String createTime;
    /** 首次写入数据表时间（创建后不再改变） */
    private String writeTime;
    /** 更新时间 */
    private String updateTime;
}
