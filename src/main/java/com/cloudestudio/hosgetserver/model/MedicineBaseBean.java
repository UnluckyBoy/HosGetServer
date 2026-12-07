package com.cloudestudio.hosgetserver.model;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @Class MedicineBaseBean
 * @Author Create By Matrix·张
 * @Date 2024/11/25 下午1:57
 * 药剂基类
 */
@Data
public class MedicineBaseBean implements Serializable {
    private String medicine_code;
    private String medicine_name;
    private String medicine_price;
    private String medicine_retail;
    private String medicine_time;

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
}
