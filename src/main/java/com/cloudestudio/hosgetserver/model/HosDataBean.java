package com.cloudestudio.hosgetserver.model;

import lombok.Data;

import java.io.Serializable;

/**
 * 数据体类-院内会诊
 *
 * @author Matrix·张
 * @Date 2024/11/13 下午1:57
 */
@Data
public class HosDataBean implements Serializable {
    private String hos_number;//住院号
    private String patient_name;//姓名
    private String patient_age;//年龄
    private String create_office;//发起科室
    private String create_doctor;//发起医生
    private String inspect_office;//会诊科室
    private String inspect_doctor;//会诊医生
    private String create_time;//发起日期
    private String finish_time;//会诊日期
    private String use_time;//会诊用时
    private String finish_type;//完成标志

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 hos_number */
    public void setHosNumber(String value) { this.hos_number = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 patient_name */
    public void setPatientName(String value) { this.patient_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 patient_age */
    public void setPatientAge(String value) { this.patient_age = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 create_office */
    public void setCreateOffice(String value) { this.create_office = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 create_doctor */
    public void setCreateDoctor(String value) { this.create_doctor = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 inspect_office */
    public void setInspectOffice(String value) { this.inspect_office = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 inspect_doctor */
    public void setInspectDoctor(String value) { this.inspect_doctor = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 create_time */
    public void setCreateTime(String value) { this.create_time = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 finish_time */
    public void setFinishTime(String value) { this.finish_time = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 use_time */
    public void setUseTime(String value) { this.use_time = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 finish_type */
    public void setFinishType(String value) { this.finish_type = value; }
}
