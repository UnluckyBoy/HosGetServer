package com.cloudestudio.hosgetserver.model;

import lombok.Data;

import java.io.Serializable;

/**
 * @Class OrderBean
 * @Author Create By Matrix·张
 * @Date 2024/11/29 下午1:19
 * 订单属性类
 */
@Data
public class OrderBean implements Serializable {
    private String order_uid;
    private String medicine_code;
    private String medicine_batch_number;
    private String order_time;
    private String order_status;
    private String order_amount;
    private String order_quantity;
    private String order_outWareHouse;

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 order_uid */
    public void setOrderUid(String value) { this.order_uid = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 medicine_code */
    public void setMedicineCode(String value) { this.medicine_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 medicine_batch_number */
    public void setMedicineBatchNumber(String value) { this.medicine_batch_number = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 order_time */
    public void setOrderTime(String value) { this.order_time = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 order_status */
    public void setOrderStatus(String value) { this.order_status = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 order_amount */
    public void setOrderAmount(String value) { this.order_amount = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 order_quantity */
    public void setOrderQuantity(String value) { this.order_quantity = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 order_outWareHouse */
    public void setOrderOutWareHouse(String value) { this.order_outWareHouse = value; }
}
