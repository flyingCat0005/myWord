package com.ruoyi.workflow.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.workflow.mapper.SysApprovalNodeMapper;
import com.ruoyi.workflow.domain.SysApprovalNode;
import com.ruoyi.workflow.service.ISysApprovalNodeService;

/**
 * 审批节点Service业务层处理
 * 
 * @author å¼ æµ·é¾
 * @date 2026-04-28
 */
@Service
public class SysApprovalNodeServiceImpl implements ISysApprovalNodeService 
{
    @Autowired
    private SysApprovalNodeMapper sysApprovalNodeMapper;

    /**
     * 查询审批节点
     * 
     * @param nodeId 审批节点主键
     * @return 审批节点
     */
    @Override
    public SysApprovalNode selectSysApprovalNodeByNodeId(Long nodeId)
    {
        return sysApprovalNodeMapper.selectSysApprovalNodeByNodeId(nodeId);
    }

    /**
     * 查询审批节点列表
     * 
     * @param sysApprovalNode 审批节点
     * @return 审批节点
     */
    @Override
    public List<SysApprovalNode> selectSysApprovalNodeList(SysApprovalNode sysApprovalNode)
    {
        return sysApprovalNodeMapper.selectSysApprovalNodeList(sysApprovalNode);
    }

    /**
     * 新增审批节点
     * 
     * @param sysApprovalNode 审批节点
     * @return 结果
     */
    @Override
    public int insertSysApprovalNode(SysApprovalNode sysApprovalNode)
    {
        sysApprovalNode.setCreateTime(DateUtils.getNowDate());
        return sysApprovalNodeMapper.insertSysApprovalNode(sysApprovalNode);
    }

    /**
     * 修改审批节点
     * 
     * @param sysApprovalNode 审批节点
     * @return 结果
     */
    @Override
    public int updateSysApprovalNode(SysApprovalNode sysApprovalNode)
    {
        sysApprovalNode.setUpdateTime(DateUtils.getNowDate());
        return sysApprovalNodeMapper.updateSysApprovalNode(sysApprovalNode);
    }

    /**
     * 批量删除审批节点
     * 
     * @param nodeIds 需要删除的审批节点主键
     * @return 结果
     */
    @Override
    public int deleteSysApprovalNodeByNodeIds(Long[] nodeIds)
    {
        return sysApprovalNodeMapper.deleteSysApprovalNodeByNodeIds(nodeIds);
    }

    /**
     * 删除审批节点信息
     * 
     * @param nodeId 审批节点主键
     * @return 结果
     */
    @Override
    public int deleteSysApprovalNodeByNodeId(Long nodeId)
    {
        return sysApprovalNodeMapper.deleteSysApprovalNodeByNodeId(nodeId);
    }
}
