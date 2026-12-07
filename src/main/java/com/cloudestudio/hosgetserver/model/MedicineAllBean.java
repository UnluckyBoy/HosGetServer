package com.cloudestudio.hosgetserver.model;

import lombok.Data;

import java.io.Serializable;

/**
 * @Class MedicineAllBean
 * @Author Create By Matrix·张
 * @Date 2024/11/29 上午8:45
 * 药剂所有属性Bean
 */
@Data
public class MedicineAllBean implements Serializable {
    private String medicine_code;
    private String medicine_name;
    private String medicine_price;
    private String medicine_retail;
    private String medicine_time;//字典创建时间
    private int medicine_batch_number;
    private int warehouse_count;
    private int canuse_count;
    private int inwarehouse_count;
    private String create_time;//生产日期
    private String towarehouse_time;
    private String towarehouse_operator;
    private String outwarehouse_time;
    private String outwarehouse_operator;
    private String ware_addr;

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 medicine_code */
    public void setMedicineCode(String value) { this.medicine_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 medicine_name */
    public void setMedicineName(String value) { this.medicine_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 medicine_price */
    public void setMedicinePrice(String value) { this.medicine_price = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 medicine_retail */
    public void setMedicineRetail(String value) { this.medicine_retail = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 medicine_time */
    public void setMedicineTime(String value) { this.medicine_time = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 medicine_batch_number */
    public void setMedicineBatchNumber(int value) { this.medicine_batch_number = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 warehouse_count */
    public void setWarehouseCount(int value) { this.warehouse_count = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 canuse_count */
    public void setCanuseCount(int value) { this.canuse_count = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 inwarehouse_count */
    public void setInwarehouseCount(int value) { this.inwarehouse_count = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 create_time */
    public void setCreateTime(String value) { this.create_time = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 towarehouse_time */
    public void setTowarehouseTime(String value) { this.towarehouse_time = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 towarehouse_operator */
    public void setTowarehouseOperator(String value) { this.towarehouse_operator = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 outwarehouse_time */
    public void setOutwarehouseTime(String value) { this.outwarehouse_time = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 outwarehouse_operator */
    public void setOutwarehouseOperator(String value) { this.outwarehouse_operator = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 ware_addr */
    public void setWareAddr(String value) { this.ware_addr = value; }
}
