package com.ruoyi.workflow.controller;

import java.util.List;

import com.ruoyi.workflow.domain.SysApprovalRecord;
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
import com.ruoyi.workflow.domain.SysApprovalInstance;
import com.ruoyi.workflow.service.ISysApprovalInstanceService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 审批实例Controller
 * 
 * @author å¼ æµ·é¾
 * @date 2026-04-28
 */
@RestController
@RequestMapping("/workflow/instance")
public class SysApprovalInstanceController extends BaseController
{
    @Autowired
    private ISysApprovalInstanceService sysApprovalInstanceService;

    /**
     * 审批操作（同意/驳回）【新增核心接口】
     */
    @PreAuthorize("@ss.hasPermi('system:instance:approve')")
    @Log(title = "审批操作", businessType = BusinessType.UPDATE)
    @PostMapping("/approve")
    public AjaxResult approve(@RequestBody SysApprovalRecord record)
    {
        return toAjax(sysApprovalInstanceService.approve(record));
    }
    /**
     * 查询审批实例列表
     */
    @PreAuthorize("@ss.hasPermi('workflow:instance:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysApprovalInstance sysApprovalInstance)
    {
        startPage();
        List<SysApprovalInstance> list = sysApprovalInstanceService.selectSysApprovalInstanceList(sysApprovalInstance);
        return getDataTable(list);
    }

    /**
     * 导出审批实例列表
     */
    @PreAuthorize("@ss.hasPermi('workflow:instance:export')")
    @Log(title = "审批实例", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysApprovalInstance sysApprovalInstance)
    {
        List<SysApprovalInstance> list = sysApprovalInstanceService.selectSysApprovalInstanceList(sysApprovalInstance);
        ExcelUtil<SysApprovalInstance> util = new ExcelUtil<SysApprovalInstance>(SysApprovalInstance.class);
        util.exportExcel(response, list, "审批实例数据");
    }

    /**
     * 获取审批实例详细信息
     */
    @PreAuthorize("@ss.hasPermi('workflow:instance:query')")
    @GetMapping(value = "/{instanceId}")
    public AjaxResult getInfo(@PathVariable("instanceId") Long instanceId)
    {
        return success(sysApprovalInstanceService.selectSysApprovalInstanceByInstanceId(instanceId));
    }

    /**
     * 新增审批实例
     */
    @PreAuthorize("@ss.hasPermi('workflow:instance:add')")
    @Log(title = "审批实例", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysApprovalInstance sysApprovalInstance)
    {
        return toAjax(sysApprovalInstanceService.insertSysApprovalInstance(sysApprovalInstance));
    }

    /**
     * 修改审批实例
     */
    @PreAuthorize("@ss.hasPermi('workflow:instance:edit')")
    @Log(title = "审批实例", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysApprovalInstance sysApprovalInstance)
    {
        return toAjax(sysApprovalInstanceService.updateSysApprovalInstance(sysApprovalInstance));
    }

    /**
     * 删除审批实例
     */
    @PreAuthorize("@ss.hasPermi('workflow:instance:remove')")
    @Log(title = "审批实例", businessType = BusinessType.DELETE)
	@DeleteMapping("/{instanceIds}")
    public AjaxResult remove(@PathVariable Long[] instanceIds)
    {
        return toAjax(sysApprovalInstanceService.deleteSysApprovalInstanceByInstanceIds(instanceIds));
    }
}
