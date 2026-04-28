package com.ruoyi.workflow.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 审批记录对象 sys_approval_record
 * 
 * @author å¼ æµ·é¾
 * @date 2026-04-28
 */
public class SysApprovalRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 记录ID */
    private Long recordId;

    /** 实例ID */
    @Excel(name = "实例ID")
    private Long instanceId;

    /** 节点ID */
    @Excel(name = "节点ID")
    private Long nodeId;

    /** 节点名称 */
    @Excel(name = "节点名称")
    private String nodeName;

    /** 审批人ID */
    @Excel(name = "审批人ID")
    private Long approveUserId;

    /** 审批人名称 */
    @Excel(name = "审批人名称")
    private String approveUserName;

    /** 审批结果（1同意 2驳回） */
    @Excel(name = "审批结果", readConverterExp = "1=同意,2=驳回")
    private Integer approveResult;

    /** 审批备注 */
    @Excel(name = "审批备注")
    private String approveRemark;

    /** 审批时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "审批时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date approveTime;

    public void setRecordId(Long recordId) 
    {
        this.recordId = recordId;
    }

    public Long getRecordId() 
    {
        return recordId;
    }

    public void setInstanceId(Long instanceId) 
    {
        this.instanceId = instanceId;
    }

    public Long getInstanceId() 
    {
        return instanceId;
    }

    public void setNodeId(Long nodeId) 
    {
        this.nodeId = nodeId;
    }

    public Long getNodeId() 
    {
        return nodeId;
    }

    public void setNodeName(String nodeName) 
    {
        this.nodeName = nodeName;
    }

    public String getNodeName() 
    {
        return nodeName;
    }

    public void setApproveUserId(Long approveUserId) 
    {
        this.approveUserId = approveUserId;
    }

    public Long getApproveUserId() 
    {
        return approveUserId;
    }

    public void setApproveUserName(String approveUserName) 
    {
        this.approveUserName = approveUserName;
    }

    public String getApproveUserName() 
    {
        return approveUserName;
    }

    public void setApproveResult(Integer approveResult) 
    {
        this.approveResult = approveResult;
    }

    public Integer getApproveResult() 
    {
        return approveResult;
    }

    public void setApproveRemark(String approveRemark) 
    {
        this.approveRemark = approveRemark;
    }

    public String getApproveRemark() 
    {
        return approveRemark;
    }

    public void setApproveTime(Date approveTime) 
    {
        this.approveTime = approveTime;
    }

    public Date getApproveTime() 
    {
        return approveTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("recordId", getRecordId())
            .append("instanceId", getInstanceId())
            .append("nodeId", getNodeId())
            .append("nodeName", getNodeName())
            .append("approveUserId", getApproveUserId())
            .append("approveUserName", getApproveUserName())
            .append("approveResult", getApproveResult())
            .append("approveRemark", getApproveRemark())
            .append("approveTime", getApproveTime())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .toString();
    }
}
