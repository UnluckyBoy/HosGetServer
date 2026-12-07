package com.cloudestudio.hosgetserver.model;

import lombok.Data;

import java.io.Serializable;

/**
 * @Class UserInfoBean
 * @Author Create By Matrix·张
 * @Date 2024/11/18 下午10:42
 * 用户信息Bean
 */
@Data
public class UserInfoBean implements Serializable {
    private String uAccount;
    private String uName;
    private String uTel;
    private String organization_name;
    private String headerImageUrl;
    private String authority_key;
    private String department_name;

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 organization_name */
    public void setOrganizationName(String value) { this.organization_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 authority_key */
    public void setAuthorityKey(String value) { this.authority_key = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 department_name */
    public void setDepartmentName(String value) { this.department_name = value; }
}
