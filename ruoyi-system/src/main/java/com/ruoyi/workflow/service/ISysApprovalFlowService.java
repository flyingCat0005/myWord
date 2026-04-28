package com.ruoyi.workflow.service;

import java.util.List;
import com.ruoyi.workflow.domain.SysApprovalFlow;

/**
 * 审批流程定义Service接口
 * 
 * @author å¼ æµ·é¾
 * @date 2026-04-28
 */
public interface ISysApprovalFlowService 
{
    /**
     * 查询审批流程定义
     * 
     * @param flowId 审批流程定义主键
     * @return 审批流程定义
     */
    public SysApprovalFlow selectSysApprovalFlowByFlowId(Long flowId);

    /**
     * 查询审批流程定义列表
     * 
     * @param sysApprovalFlow 审批流程定义
     * @return 审批流程定义集合
     */
    public List<SysApprovalFlow> selectSysApprovalFlowList(SysApprovalFlow sysApprovalFlow);

    /**
     * 新增审批流程定义
     * 
     * @param sysApprovalFlow 审批流程定义
     * @return 结果
     */
    public int insertSysApprovalFlow(SysApprovalFlow sysApprovalFlow);

    /**
     * 修改审批流程定义
     * 
     * @param sysApprovalFlow 审批流程定义
     * @return 结果
     */
    public int updateSysApprovalFlow(SysApprovalFlow sysApprovalFlow);

    /**
     * 批量删除审批流程定义
     * 
     * @param flowIds 需要删除的审批流程定义主键集合
     * @return 结果
     */
    public int deleteSysApprovalFlowByFlowIds(Long[] flowIds);

    /**
     * 删除审批流程定义信息
     * 
     * @param flowId 审批流程定义主键
     * @return 结果
     */
    public int deleteSysApprovalFlowByFlowId(Long flowId);
}
