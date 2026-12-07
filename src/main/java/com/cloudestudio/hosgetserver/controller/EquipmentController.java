package com.cloudestudio.hosgetserver.controller;

import com.cloudestudio.hosgetserver.model.OfficeEquipment;
import com.cloudestudio.hosgetserver.model.paramBody.OfficeEquipmentBody;
import com.cloudestudio.hosgetserver.service.OfficeEquipmentService;
import com.cloudestudio.hosgetserver.webTools.WebServerResponse;
import com.google.gson.Gson;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Class EquipmentController
 * @Date 2026/12/7
 * 办公设备台账接口：创建 / 修改 / 报废 / 查询
 * 返回格式与项目其他接口一致（WebServerResponse）
 */
@Controller
@RequestMapping("/EquipmentApi")
public class EquipmentController {
    @Autowired
    private OfficeEquipmentService officeEquipmentService;

    private static final Gson gson = new Gson();

    /**
     * 创建设备
     * POST /EquipmentApi/create
     * body: {deviceName,deviceType,department,useDate,scrapDate,remark,createOpreator?,itemId?(可留空)}
     * createOpreator 为创建人，对应表列 create_opreator
     */
    @RequestMapping("/create")
    public void create(HttpServletResponse response, @RequestBody OfficeEquipmentBody body) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        try {
            OfficeEquipment created = officeEquipmentService.createEquipment(body);
            response.getWriter().write(gson.toJson(WebServerResponse.success("新增成功", created)));
        } catch (IllegalArgumentException e) {
            response.getWriter().write(gson.toJson(WebServerResponse.failure(e.getMessage())));
        } catch (Exception e) {
            response.getWriter().write(gson.toJson(WebServerResponse.failure("新增设备异常：" + e.getMessage())));
        }
    }

    /**
     * 修改设备（已报废不可修改）
     * POST /EquipmentApi/update
     * body: {itemId,deviceName,deviceType,department,useDate,scrapDate,remark,updateOpreator?}
     * updateOpreator 为修改人，对应表列 update_opreator
     */
    @RequestMapping("/update")
    public void update(HttpServletResponse response, @RequestBody OfficeEquipmentBody body) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        try {
            boolean updated = officeEquipmentService.updateEquipment(body);
            if (!updated) {
                response.getWriter().write(gson.toJson(WebServerResponse.failure("修改设备失败")));
                return;
            }
            OfficeEquipment saved = officeEquipmentService.getById(body.getItemId().trim());
            response.getWriter().write(gson.toJson(WebServerResponse.success("编辑成功", saved)));
        } catch (IllegalArgumentException e) {
            response.getWriter().write(gson.toJson(WebServerResponse.failure(e.getMessage())));
        } catch (Exception e) {
            response.getWriter().write(gson.toJson(WebServerResponse.failure("修改设备异常：" + e.getMessage())));
        }
    }

    /**
     * 报废设备（保留记录，仅置状态）
     * POST /EquipmentApi/scrap?itemId=ITEM-001&scrapOpreator=张有坤
     * scrapOpreator 为报废人，对应表列 scrap_opreator，可不传
     */
    @RequestMapping("/scrap")
    public void scrap(HttpServletResponse response,
                      @RequestParam("itemId") String itemId,
                      @RequestParam(value = "scrapOpreator", required = false) String scrapOpreator) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        try {
            boolean scrapped = officeEquipmentService.scrapEquipment(itemId, scrapOpreator);
            if (!scrapped) {
                response.getWriter().write(gson.toJson(WebServerResponse.failure("报废设备失败")));
                return;
            }
            response.getWriter().write(gson.toJson(WebServerResponse.success("报废成功",
                    officeEquipmentService.getById(itemId.trim()))));
        } catch (IllegalArgumentException e) {
            response.getWriter().write(gson.toJson(WebServerResponse.failure(e.getMessage())));
        } catch (Exception e) {
            response.getWriter().write(gson.toJson(WebServerResponse.failure("报废设备异常：" + e.getMessage())));
        }
    }

    /**
     * 按使用时间范围查询设备台账（不传日期查全部）
     * POST /EquipmentApi/query?startDate=2022-01-01&endDate=2022-12-31
     */
    @RequestMapping("/query")
    public void query(HttpServletResponse response,
                      @RequestParam(value = "startDate", required = false) String startDate,
                      @RequestParam(value = "endDate", required = false) String endDate) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        try {
            List<OfficeEquipment> list = officeEquipmentService.queryEquipment(startDate, endDate);
            Map<String, Object> data = new HashMap<>();
            data.put("equipmentList", list);
            response.getWriter().write(gson.toJson(WebServerResponse.success("请求成功", data)));
        } catch (Exception e) {
            response.getWriter().write(gson.toJson(WebServerResponse.failure("查询设备异常：" + e.getMessage())));
        }
    }
}
