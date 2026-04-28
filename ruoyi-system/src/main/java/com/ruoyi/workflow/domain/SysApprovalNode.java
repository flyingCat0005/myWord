package com.ruoyi.workflow.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 审批节点对象 sys_approval_node
 * 
 * @author å¼ æµ·é¾
 * @date 2026-04-28
 */
public class SysApprovalNode extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 节点ID */
    private Long nodeId;

    /** 流程ID */
    @Excel(name = "流程ID")
    private Long flowId;

    /** 节点名称 */
    @Excel(name = "节点名称")
    private String nodeName;

    /** 审批人类型（1指定用户 2指定角色 3上级部门） */
    @Excel(name = "审批人类型", readConverterExp = "1=指定用户,2=指定角色,3=上级部门")
    private Integer nodeType;

    /** 节点排序（从小到大） */
    @Excel(name = "节点排序", readConverterExp = "从=小到大")
    private Long nodeSort;

    /** 指定审批人ID（多个用,分隔） */
    @Excel(name = "指定审批人ID", readConverterExp = "多=个用,分隔")
    private String approveUserIds;

    /** 指定审批角色ID（多个用,分隔） */
    @Excel(name = "指定审批角色ID", readConverterExp = "多=个用,分隔")
    private String approveRoleIds;

    /** 节点触发条件（JSON格式） */
    @Excel(name = "节点触发条件", readConverterExp = "J=SON格式")
    private String conditionRule;

    public void setNodeId(Long nodeId) 
    {
        this.nodeId = nodeId;
    }

    public Long getNodeId() 
    {
        return nodeId;
    }

    public void setFlowId(Long flowId) 
    {
        this.flowId = flowId;
    }

    public Long getFlowId() 
    {
        return flowId;
    }

    public void setNodeName(String nodeName) 
    {
        this.nodeName = nodeName;
    }

    public String getNodeName() 
    {
        return nodeName;
    }

    public void setNodeType(Integer nodeType) 
    {
        this.nodeType = nodeType;
    }

    public Integer getNodeType() 
    {
        return nodeType;
    }

    public void setNodeSort(Long nodeSort) 
    {
        this.nodeSort = nodeSort;
    }

    public Long getNodeSort() 
    {
        return nodeSort;
    }

    public void setApproveUserIds(String approveUserIds) 
    {
        this.approveUserIds = approveUserIds;
    }

    public String getApproveUserIds() 
    {
        return approveUserIds;
    }

    public void setApproveRoleIds(String approveRoleIds) 
    {
        this.approveRoleIds = approveRoleIds;
    }

    public String getApproveRoleIds() 
    {
        return approveRoleIds;
    }

    public void setConditionRule(String conditionRule) 
    {
        this.conditionRule = conditionRule;
    }

    public String getConditionRule() 
    {
        return conditionRule;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("nodeId", getNodeId())
            .append("flowId", getFlowId())
            .append("nodeName", getNodeName())
            .append("nodeType", getNodeType())
            .append("nodeSort", getNodeSort())
            .append("approveUserIds", getApproveUserIds())
            .append("approveRoleIds", getApproveRoleIds())
            .append("conditionRule", getConditionRule())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
