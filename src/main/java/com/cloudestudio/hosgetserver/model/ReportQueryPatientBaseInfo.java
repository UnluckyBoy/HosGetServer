package com.cloudestudio.hosgetserver.model;

import lombok.Data;

/**
 * @Class ReportQueryPaitentBaseInfo
 * @Author Create By Matrix·张
 * @Date 2025/1/1 上午9:21
 * 报告卡填写查询患者基本信息类
 */
@Data
public class ReportQueryPatientBaseInfo {
    private String serial_number;
    private String patient_name;
    private String patient_idcard;
    private String gender_code;
    private String gender_name;
    private String patient_age;
    private String contract_tel;
    private String contracts;
    private String workunit;

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 serial_number */
    public void setSerialNumber(String value) { this.serial_number = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 patient_name */
    public void setPatientName(String value) { this.patient_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 patient_idcard */
    public void setPatientIdcard(String value) { this.patient_idcard = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 gender_code */
    public void setGenderCode(String value) { this.gender_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 gender_name */
    public void setGenderName(String value) { this.gender_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 patient_age */
    public void setPatientAge(String value) { this.patient_age = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 contract_tel */
    public void setContractTel(String value) { this.contract_tel = value; }
}
