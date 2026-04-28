package com.ruoyi.workflow.service;

import java.util.List;
import com.ruoyi.workflow.domain.SysApprovalInstance;
import com.ruoyi.workflow.domain.SysApprovalRecord;

/**
 * 审批实例Service接口
 * 
 * @author å¼ æµ·é¾
 * @date 2026-04-28
 */
public interface ISysApprovalInstanceService 
{
    int approve(SysApprovalRecord record);

    /**
     * 查询审批实例
     * 
     * @param instanceId 审批实例主键
     * @return 审批实例
     */
    public SysApprovalInstance selectSysApprovalInstanceByInstanceId(Long instanceId);

    /**
     * 查询审批实例列表
     * 
     * @param sysApprovalInstance 审批实例
     * @return 审批实例集合
     */
    public List<SysApprovalInstance> selectSysApprovalInstanceList(SysApprovalInstance sysApprovalInstance);

    /**
     * 新增审批实例
     * 
     * @param sysApprovalInstance 审批实例
     * @return 结果
     */
    public int insertSysApprovalInstance(SysApprovalInstance sysApprovalInstance);

    /**
     * 修改审批实例
     * 
     * @param sysApprovalInstance 审批实例
     * @return 结果
     */
    public int updateSysApprovalInstance(SysApprovalInstance sysApprovalInstance);

    /**
     * 批量删除审批实例
     * 
     * @param instanceIds 需要删除的审批实例主键集合
     * @return 结果
     */
    public int deleteSysApprovalInstanceByInstanceIds(Long[] instanceIds);

    /**
     * 删除审批实例信息
     * 
     * @param instanceId 审批实例主键
     * @return 结果
     */
    public int deleteSysApprovalInstanceByInstanceId(Long instanceId);
}
