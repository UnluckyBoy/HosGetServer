package com.cloudestudio.hosgetserver.model;

import lombok.Data;

import java.io.Serializable;

/**
 * @Class AddrInfo
 * @Author Create By Matrix·张
 * @Date 2025/1/1 下午10:13
 * 区域代码类
 */
@Data
public class AddrInfo implements Serializable {
    private String addr_code;
    private String addr_name;

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 addr_code */
    public void setAddrCode(String value) { this.addr_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 addr_name */
    public void setAddrName(String value) { this.addr_name = value; }
}
