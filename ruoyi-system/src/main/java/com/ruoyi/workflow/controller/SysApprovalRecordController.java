package com.ruoyi.workflow.controller;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.workflow.domain.SysApprovalRecord;
import com.ruoyi.workflow.service.ISysApprovalRecordService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 审批记录Controller
 * 
 * @author å¼ æµ·é¾
 * @date 2026-04-28
 */
@RestController
@RequestMapping("/workflow/record")
public class SysApprovalRecordController extends BaseController
{
    @Autowired
    private ISysApprovalRecordService sysApprovalRecordService;

    /**
     * 查询审批记录列表
     */
    @PreAuthorize("@ss.hasPermi('workflow:record:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysApprovalRecord sysApprovalRecord)
    {
        startPage();
        List<SysApprovalRecord> list = sysApprovalRecordService.selectSysApprovalRecordList(sysApprovalRecord);
        return getDataTable(list);
    }

    /**
     * 导出审批记录列表
     */
    @PreAuthorize("@ss.hasPermi('workflow:record:export')")
    @Log(title = "审批记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysApprovalRecord sysApprovalRecord)
    {
        List<SysApprovalRecord> list = sysApprovalRecordService.selectSysApprovalRecordList(sysApprovalRecord);
        ExcelUtil<SysApprovalRecord> util = new ExcelUtil<SysApprovalRecord>(SysApprovalRecord.class);
        util.exportExcel(response, list, "审批记录数据");
    }

    /**
     * 获取审批记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('workflow:record:query')")
    @GetMapping(value = "/{recordId}")
    public AjaxResult getInfo(@PathVariable("recordId") Long recordId)
    {
        return success(sysApprovalRecordService.selectSysApprovalRecordByRecordId(recordId));
    }

    /**
     * 新增审批记录
     */
    @PreAuthorize("@ss.hasPermi('workflow:record:add')")
    @Log(title = "审批记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysApprovalRecord sysApprovalRecord)
    {
        return toAjax(sysApprovalRecordService.insertSysApprovalRecord(sysApprovalRecord));
    }

    /**
     * 修改审批记录
     */
    @PreAuthorize("@ss.hasPermi('workflow:record:edit')")
    @Log(title = "审批记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysApprovalRecord sysApprovalRecord)
    {
        return toAjax(sysApprovalRecordService.updateSysApprovalRecord(sysApprovalRecord));
    }

    /**
     * 删除审批记录
     */
    @PreAuthorize("@ss.hasPermi('workflow:record:remove')")
    @Log(title = "审批记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{recordIds}")
    public AjaxResult remove(@PathVariable Long[] recordIds)
    {
        return toAjax(sysApprovalRecordService.deleteSysApprovalRecordByRecordIds(recordIds));
    }
}
