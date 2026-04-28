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
import com.ruoyi.workflow.domain.SysApprovalFlow;
import com.ruoyi.workflow.service.ISysApprovalFlowService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 审批流程定义Controller
 * 
 * @author å¼ æµ·é¾
 * @date 2026-04-28
 */
@RestController
@RequestMapping("/workflow/flow")
public class SysApprovalFlowController extends BaseController
{
    @Autowired
    private ISysApprovalFlowService sysApprovalFlowService;

    /**
     * 查询审批流程定义列表
     */
    @PreAuthorize("@ss.hasPermi('workflow:flow:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysApprovalFlow sysApprovalFlow)
    {
        startPage();
        List<SysApprovalFlow> list = sysApprovalFlowService.selectSysApprovalFlowList(sysApprovalFlow);
        return getDataTable(list);
    }

    /**
     * 导出审批流程定义列表
     */
    @PreAuthorize("@ss.hasPermi('workflow:flow:export')")
    @Log(title = "审批流程定义", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysApprovalFlow sysApprovalFlow)
    {
        List<SysApprovalFlow> list = sysApprovalFlowService.selectSysApprovalFlowList(sysApprovalFlow);
        ExcelUtil<SysApprovalFlow> util = new ExcelUtil<SysApprovalFlow>(SysApprovalFlow.class);
        util.exportExcel(response, list, "审批流程定义数据");
    }

    /**
     * 获取审批流程定义详细信息
     */
    @PreAuthorize("@ss.hasPermi('workflow:flow:query')")
    @GetMapping(value = "/{flowId}")
    public AjaxResult getInfo(@PathVariable("flowId") Long flowId)
    {
        return success(sysApprovalFlowService.selectSysApprovalFlowByFlowId(flowId));
    }

    /**
     * 新增审批流程定义
     */
    @PreAuthorize("@ss.hasPermi('workflow:flow:add')")
    @Log(title = "审批流程定义", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysApprovalFlow sysApprovalFlow)
    {
        return toAjax(sysApprovalFlowService.insertSysApprovalFlow(sysApprovalFlow));
    }

    /**
     * 修改审批流程定义
     */
    @PreAuthorize("@ss.hasPermi('workflow:flow:edit')")
    @Log(title = "审批流程定义", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysApprovalFlow sysApprovalFlow)
    {
        return toAjax(sysApprovalFlowService.updateSysApprovalFlow(sysApprovalFlow));
    }

    /**
     * 删除审批流程定义
     */
    @PreAuthorize("@ss.hasPermi('workflow:flow:remove')")
    @Log(title = "审批流程定义", businessType = BusinessType.DELETE)
	@DeleteMapping("/{flowIds}")
    public AjaxResult remove(@PathVariable Long[] flowIds)
    {
        return toAjax(sysApprovalFlowService.deleteSysApprovalFlowByFlowIds(flowIds));
    }
}
