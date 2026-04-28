package com.ruoyi.workflow.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.workflow.mapper.SysApprovalFlowMapper;
import com.ruoyi.workflow.domain.SysApprovalFlow;
import com.ruoyi.workflow.service.ISysApprovalFlowService;

/**
 * 审批流程定义Service业务层处理
 * 
 * @author å¼ æµ·é¾
 * @date 2026-04-28
 */
@Service
public class SysApprovalFlowServiceImpl implements ISysApprovalFlowService 
{
    @Autowired
    private SysApprovalFlowMapper sysApprovalFlowMapper;

    /**
     * 查询审批流程定义
     * 
     * @param flowId 审批流程定义主键
     * @return 审批流程定义
     */
    @Override
    public SysApprovalFlow selectSysApprovalFlowByFlowId(Long flowId)
    {
        return sysApprovalFlowMapper.selectSysApprovalFlowByFlowId(flowId);
    }

    /**
     * 查询审批流程定义列表
     * 
     * @param sysApprovalFlow 审批流程定义
     * @return 审批流程定义
     */
    @Override
    public List<SysApprovalFlow> selectSysApprovalFlowList(SysApprovalFlow sysApprovalFlow)
    {
        return sysApprovalFlowMapper.selectSysApprovalFlowList(sysApprovalFlow);
    }

    /**
     * 新增审批流程定义
     * 
     * @param sysApprovalFlow 审批流程定义
     * @return 结果
     */
    @Override
    public int insertSysApprovalFlow(SysApprovalFlow sysApprovalFlow)
    {
        sysApprovalFlow.setCreateTime(DateUtils.getNowDate());
        return sysApprovalFlowMapper.insertSysApprovalFlow(sysApprovalFlow);
    }

    /**
     * 修改审批流程定义
     * 
     * @param sysApprovalFlow 审批流程定义
     * @return 结果
     */
    @Override
    public int updateSysApprovalFlow(SysApprovalFlow sysApprovalFlow)
    {
        sysApprovalFlow.setUpdateTime(DateUtils.getNowDate());
        return sysApprovalFlowMapper.updateSysApprovalFlow(sysApprovalFlow);
    }

    /**
     * 批量删除审批流程定义
     * 
     * @param flowIds 需要删除的审批流程定义主键
     * @return 结果
     */
    @Override
    public int deleteSysApprovalFlowByFlowIds(Long[] flowIds)
    {
        return sysApprovalFlowMapper.deleteSysApprovalFlowByFlowIds(flowIds);
    }

    /**
     * 删除审批流程定义信息
     * 
     * @param flowId 审批流程定义主键
     * @return 结果
     */
    @Override
    public int deleteSysApprovalFlowByFlowId(Long flowId)
    {
        return sysApprovalFlowMapper.deleteSysApprovalFlowByFlowId(flowId);
    }
}
