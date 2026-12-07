package com.cloudestudio.hosgetserver.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cloudestudio.hosgetserver.model.OfficeEquipment;
import com.cloudestudio.hosgetserver.model.paramBody.OfficeEquipmentBody;

import java.util.List;

/**
 * @Class OfficeEquipmentService
 * @Date 2026/12/7
 * 办公设备台账服务接口（MyBatis-Plus IService）
 */
public interface OfficeEquipmentService extends IService<OfficeEquipment> {
    /** 创建设备，itemId 留空时自动生成 */
    OfficeEquipment createEquipment(OfficeEquipmentBody body);

    /** 修改设备（已报废设备不可修改） */
    boolean updateEquipment(OfficeEquipmentBody body);

    /** 报废设备（保留记录，仅置为已报废状态） */
    boolean scrapEquipment(String itemId, String scrapOpreator);

    /** 按使用时间范围查询设备台账 */
    List<OfficeEquipment> queryEquipment(String startDate, String endDate);
}
