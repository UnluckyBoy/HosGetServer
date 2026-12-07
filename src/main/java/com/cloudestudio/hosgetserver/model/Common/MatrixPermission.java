package com.cloudestudio.hosgetserver.model.Common;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @Class Permission
 * @Author Create By Matrix·张
 * @Date 2026/6/4 上午11:08
 * 权限实体类
 */
@Data
public class MatrixPermission implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String authority_type;
    private String authority_type_name;
    private String authority_name;
    private String authority_code;

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 authority_type */
    public void setAuthorityType(String value) { this.authority_type = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 authority_type_name */
    public void setAuthorityTypeName(String value) { this.authority_type_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 authority_name */
    public void setAuthorityName(String value) { this.authority_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 authority_code */
    public void setAuthorityCode(String value) { this.authority_code = value; }
}
