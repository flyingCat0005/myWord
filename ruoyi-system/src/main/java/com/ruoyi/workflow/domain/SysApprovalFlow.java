package com.ruoyi.workflow.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 审批流程定义对象 sys_approval_flow
 * 
 * @author å¼ æµ·é¾
 * @date 2026-04-28
 */
public class SysApprovalFlow extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 流程ID */
    private Long flowId;

    /** 流程名称 */
    @Excel(name = "流程名称")
    private String flowName;

    /** 流程编码 */
    @Excel(name = "流程编码")
    private String flowCode;

    /** 流程描述 */
    @Excel(name = "流程描述")
    private String flowDesc;

    /** 状态（0禁用 1启用） */
    @Excel(name = "状态", readConverterExp = "0=禁用,1=启用")
    private Integer status;

    public void setFlowId(Long flowId) 
    {
        this.flowId = flowId;
    }

    public Long getFlowId() 
    {
        return flowId;
    }

    public void setFlowName(String flowName) 
    {
        this.flowName = flowName;
    }

    public String getFlowName() 
    {
        return flowName;
    }

    public void setFlowCode(String flowCode) 
    {
        this.flowCode = flowCode;
    }

    public String getFlowCode() 
    {
        return flowCode;
    }

    public void setFlowDesc(String flowDesc) 
    {
        this.flowDesc = flowDesc;
    }

    public String getFlowDesc() 
    {
        return flowDesc;
    }

    public void setStatus(Integer status) 
    {
        this.status = status;
    }

    public Integer getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("flowId", getFlowId())
            .append("flowName", getFlowName())
            .append("flowCode", getFlowCode())
            .append("flowDesc", getFlowDesc())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
