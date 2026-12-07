package com.cloudestudio.hosgetserver.model.ReportBean;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @Class SettlementBean
 * @Author Create By Matrix·张
 * @Date 2025/12/29 下午10:34
 * 门诊结算实体类
 */
@Data
public class SettlementBean implements Serializable {
    private String PATIENT_NAME;
    private String IDCARD_NUMBER;
    private String VISIT_NUMBER;
    private String SETTLEMENT_NUMBER;
    private String SETTLEMENT_TYPE;
    private String OPERATION_TIME;
    private String OPERATOR_NAME;
    private BigDecimal TOTAL_EXPENSES;
    private BigDecimal CASH_PAYMENT;
    private BigDecimal MEDICAL_TOTAL_AMOUNT;
    private BigDecimal BASIC_MEDICAL_AMOUNT;
    private BigDecimal PERSONAL_AMOUNT;
    private BigDecimal HOS_AMOUNT;
    private BigDecimal ASSISTANCE_AMOUNT;
    private BigDecimal CIVIL_SERVANT_AMOUNT;
    private BigDecimal SERIOUS_ILLNESS_AMOUNT;
    private BigDecimal BALANCE_PERSONAL_ACCOUNT;

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 PATIENT_NAME */
    public void setPATIENTNAME(String value) { this.PATIENT_NAME = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 IDCARD_NUMBER */
    public void setIDCARDNUMBER(String value) { this.IDCARD_NUMBER = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 VISIT_NUMBER */
    public void setVISITNUMBER(String value) { this.VISIT_NUMBER = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 SETTLEMENT_NUMBER */
    public void setSETTLEMENTNUMBER(String value) { this.SETTLEMENT_NUMBER = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 SETTLEMENT_TYPE */
    public void setSETTLEMENTTYPE(String value) { this.SETTLEMENT_TYPE = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 OPERATION_TIME */
    public void setOPERATIONTIME(String value) { this.OPERATION_TIME = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 OPERATOR_NAME */
    public void setOPERATORNAME(String value) { this.OPERATOR_NAME = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 TOTAL_EXPENSES */
    public void setTOTALEXPENSES(BigDecimal value) { this.TOTAL_EXPENSES = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 CASH_PAYMENT */
    public void setCASHPAYMENT(BigDecimal value) { this.CASH_PAYMENT = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 MEDICAL_TOTAL_AMOUNT */
    public void setMEDICALTOTALAMOUNT(BigDecimal value) { this.MEDICAL_TOTAL_AMOUNT = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 BASIC_MEDICAL_AMOUNT */
    public void setBASICMEDICALAMOUNT(BigDecimal value) { this.BASIC_MEDICAL_AMOUNT = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 PERSONAL_AMOUNT */
    public void setPERSONALAMOUNT(BigDecimal value) { this.PERSONAL_AMOUNT = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 HOS_AMOUNT */
    public void setHOSAMOUNT(BigDecimal value) { this.HOS_AMOUNT = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 ASSISTANCE_AMOUNT */
    public void setASSISTANCEAMOUNT(BigDecimal value) { this.ASSISTANCE_AMOUNT = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 CIVIL_SERVANT_AMOUNT */
    public void setCIVILSERVANTAMOUNT(BigDecimal value) { this.CIVIL_SERVANT_AMOUNT = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 SERIOUS_ILLNESS_AMOUNT */
    public void setSERIOUSILLNESSAMOUNT(BigDecimal value) { this.SERIOUS_ILLNESS_AMOUNT = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 BALANCE_PERSONAL_ACCOUNT */
    public void setBALANCEPERSONALACCOUNT(BigDecimal value) { this.BALANCE_PERSONAL_ACCOUNT = value; }
}
