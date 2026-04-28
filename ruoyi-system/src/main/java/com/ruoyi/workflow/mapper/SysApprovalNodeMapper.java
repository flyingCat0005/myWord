package com.ruoyi.workflow.mapper;

import java.util.List;
import com.ruoyi.workflow.domain.SysApprovalNode;
import io.lettuce.core.dynamic.annotation.Param;

/**
 * 审批节点Mapper接口
 * 
 * @author å¼ æµ·é¾
 * @date 2026-04-28
 */
public interface SysApprovalNodeMapper 
{
    /**
     * 根据流程ID查询审批节点列表
     * @param flowId 流程ID
     * @return 审批节点列表
     */
    List<SysApprovalNode> selectSysApprovalNodeListByFlowId(@Param("flowId") Long flowId);

    /**
     * 查询审批节点
     * 
     * @param nodeId 审批节点主键
     * @return 审批节点
     */
    public SysApprovalNode selectSysApprovalNodeByNodeId(Long nodeId);

    /**
     * 查询审批节点列表
     * 
     * @param sysApprovalNode 审批节点
     * @return 审批节点集合
     */
    public List<SysApprovalNode> selectSysApprovalNodeList(SysApprovalNode sysApprovalNode);

    /**
     * 新增审批节点
     * 
     * @param sysApprovalNode 审批节点
     * @return 结果
     */
    public int insertSysApprovalNode(SysApprovalNode sysApprovalNode);

    /**
     * 修改审批节点
     * 
     * @param sysApprovalNode 审批节点
     * @return 结果
     */
    public int updateSysApprovalNode(SysApprovalNode sysApprovalNode);

    /**
     * 删除审批节点
     * 
     * @param nodeId 审批节点主键
     * @return 结果
     */
    public int deleteSysApprovalNodeByNodeId(Long nodeId);

    /**
     * 批量删除审批节点
     * 
     * @param nodeIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysApprovalNodeByNodeIds(Long[] nodeIds);
}
