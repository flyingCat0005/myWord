package com.ruoyi.workflow.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 审批实例对象 sys_approval_instance
 * 
 * @author å¼ æµ·é¾
 * @date 2026-04-28
 */
public class SysApprovalInstance extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 实例ID */
    private Long instanceId;

    /** 流程ID */
    @Excel(name = "流程ID")
    private Long flowId;

    /** 流程名称 */
    @Excel(name = "流程名称")
    private String flowName;

    /** 申请人ID */
    @Excel(name = "申请人ID")
    private Long applyUserId;

    /** 申请人名称 */
    @Excel(name = "申请人名称")
    private String applyUserName;

    /** 申请部门ID */
    @Excel(name = "申请部门ID")
    private Long applyDeptId;

    /** 申请时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "申请时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date applyTime;

    /** 申请内容 */
    @Excel(name = "申请内容")
    private String applyContent;

    /** 当前节点ID */
    @Excel(name = "当前节点ID")
    private Long currentNodeId;

    /** 当前节点名称 */
    @Excel(name = "当前节点名称")
    private String currentNodeName;

    /** 状态（0待审批 1审批中 2已通过 3已驳回） */
    @Excel(name = "状态", readConverterExp = "0=待审批,1=审批中,2=已通过,3=已驳回")
    private Integer status;

    /** 完成时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "完成时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date finishTime;

    public void setInstanceId(Long instanceId) 
    {
        this.instanceId = instanceId;
    }

    public Long getInstanceId() 
    {
        return instanceId;
    }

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

    public void setApplyUserId(Long applyUserId) 
    {
        this.applyUserId = applyUserId;
    }

    public Long getApplyUserId() 
    {
        return applyUserId;
    }

    public void setApplyUserName(String applyUserName) 
    {
        this.applyUserName = applyUserName;
    }

    public String getApplyUserName() 
    {
        return applyUserName;
    }

    public void setApplyDeptId(Long applyDeptId) 
    {
        this.applyDeptId = applyDeptId;
    }

    public Long getApplyDeptId() 
    {
        return applyDeptId;
    }

    public void setApplyTime(Date applyTime) 
    {
        this.applyTime = applyTime;
    }

    public Date getApplyTime() 
    {
        return applyTime;
    }

    public void setApplyContent(String applyContent) 
    {
        this.applyContent = applyContent;
    }

    public String getApplyContent() 
    {
        return applyContent;
    }

    public void setCurrentNodeId(Long currentNodeId) 
    {
        this.currentNodeId = currentNodeId;
    }

    public Long getCurrentNodeId() 
    {
        return currentNodeId;
    }

    public void setCurrentNodeName(String currentNodeName) 
    {
        this.currentNodeName = currentNodeName;
    }

    public String getCurrentNodeName() 
    {
        return currentNodeName;
    }

    public void setStatus(Integer status) 
    {
        this.status = status;
    }

    public Integer getStatus() 
    {
        return status;
    }

    public void setFinishTime(Date finishTime) 
    {
        this.finishTime = finishTime;
    }

    public Date getFinishTime() 
    {
        return finishTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("instanceId", getInstanceId())
            .append("flowId", getFlowId())
            .append("flowName", getFlowName())
            .append("applyUserId", getApplyUserId())
            .append("applyUserName", getApplyUserName())
            .append("applyDeptId", getApplyDeptId())
            .append("applyTime", getApplyTime())
            .append("applyContent", getApplyContent())
            .append("currentNodeId", getCurrentNodeId())
            .append("currentNodeName", getCurrentNodeName())
            .append("status", getStatus())
            .append("finishTime", getFinishTime())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
