package com.cloudestudio.hosgetserver.model;

import lombok.Data;

import java.io.Serializable;

/**
 * @Class PrintStyleBean
 * @Author Create By Matrix·张
 * @Date 2024/11/26 下午3:28
 * 打印格式实体
 */
@Data
public class PrintStyleBean implements Serializable {
    private int print_code;
    private String print_name;
    private String print_style;

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 print_code */
    public void setPrintCode(int value) { this.print_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 print_name */
    public void setPrintName(String value) { this.print_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 print_style */
    public void setPrintStyle(String value) { this.print_style = value; }
}
