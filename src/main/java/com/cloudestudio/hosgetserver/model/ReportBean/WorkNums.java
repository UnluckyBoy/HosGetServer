package com.cloudestudio.hosgetserver.model.ReportBean;

import lombok.Data;

import java.io.Serializable;

/**
 * @Class WorkNums
 * @Author Create By Matrix·张
 * @Date 2025/12/23 上午9:50
 * 门诊医生工作量实体
 */
@Data
public class WorkNums implements Serializable {
    private String M_DOCTOR;
    private String M_DEP;
    private String M_TYPE;
    private int PATIENT_NUM;

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 M_DOCTOR */
    public void setMDOCTOR(String value) { this.M_DOCTOR = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 M_DEP */
    public void setMDEP(String value) { this.M_DEP = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 M_TYPE */
    public void setMTYPE(String value) { this.M_TYPE = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 PATIENT_NUM */
    public void setPATIENTNUM(int value) { this.PATIENT_NUM = value; }
}
