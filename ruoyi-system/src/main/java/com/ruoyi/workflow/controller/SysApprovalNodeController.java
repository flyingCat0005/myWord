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
import com.ruoyi.workflow.domain.SysApprovalNode;
import com.ruoyi.workflow.service.ISysApprovalNodeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 审批节点Controller
 * 
 * @author å¼ æµ·é¾
 * @date 2026-04-28
 */
@RestController
@RequestMapping("/workflow/node")
public class SysApprovalNodeController extends BaseController
{
    @Autowired
    private ISysApprovalNodeService sysApprovalNodeService;

    /**
     * 查询审批节点列表
     */
    @PreAuthorize("@ss.hasPermi('workflow:node:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysApprovalNode sysApprovalNode)
    {
        startPage();
        List<SysApprovalNode> list = sysApprovalNodeService.selectSysApprovalNodeList(sysApprovalNode);
        return getDataTable(list);
    }

    /**
     * 导出审批节点列表
     */
    @PreAuthorize("@ss.hasPermi('workflow:node:export')")
    @Log(title = "审批节点", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysApprovalNode sysApprovalNode)
    {
        List<SysApprovalNode> list = sysApprovalNodeService.selectSysApprovalNodeList(sysApprovalNode);
        ExcelUtil<SysApprovalNode> util = new ExcelUtil<SysApprovalNode>(SysApprovalNode.class);
        util.exportExcel(response, list, "审批节点数据");
    }

    /**
     * 获取审批节点详细信息
     */
    @PreAuthorize("@ss.hasPermi('workflow:node:query')")
    @GetMapping(value = "/{nodeId}")
    public AjaxResult getInfo(@PathVariable("nodeId") Long nodeId)
    {
        return success(sysApprovalNodeService.selectSysApprovalNodeByNodeId(nodeId));
    }

    /**
     * 新增审批节点
     */
    @PreAuthorize("@ss.hasPermi('workflow:node:add')")
    @Log(title = "审批节点", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysApprovalNode sysApprovalNode)
    {
        return toAjax(sysApprovalNodeService.insertSysApprovalNode(sysApprovalNode));
    }

    /**
     * 修改审批节点
     */
    @PreAuthorize("@ss.hasPermi('workflow:node:edit')")
    @Log(title = "审批节点", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysApprovalNode sysApprovalNode)
    {
        return toAjax(sysApprovalNodeService.updateSysApprovalNode(sysApprovalNode));
    }

    /**
     * 删除审批节点
     */
    @PreAuthorize("@ss.hasPermi('workflow:node:remove')")
    @Log(title = "审批节点", businessType = BusinessType.DELETE)
	@DeleteMapping("/{nodeIds}")
    public AjaxResult remove(@PathVariable Long[] nodeIds)
    {
        return toAjax(sysApprovalNodeService.deleteSysApprovalNodeByNodeIds(nodeIds));
    }
}
