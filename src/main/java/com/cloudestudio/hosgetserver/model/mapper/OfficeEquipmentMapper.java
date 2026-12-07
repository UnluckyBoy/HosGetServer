package com.cloudestudio.hosgetserver.model.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cloudestudio.hosgetserver.model.OfficeEquipment;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

/**
 * @Class OfficeEquipmentMapper
 * @Date 2026/12/7
 * 办公设备台账 Mapper，继承 MyBatis-Plus BaseMapper 获得基础 CRUD
 */
@Mapper
@Repository
public interface OfficeEquipmentMapper extends BaseMapper<OfficeEquipment> {
}
