package com.ruoyi.workflow.service;

import java.util.List;
import com.ruoyi.workflow.domain.SysApprovalRecord;

/**
 * 审批记录Service接口
 * 
 * @author å¼ æµ·é¾
 * @date 2026-04-28
 */
public interface ISysApprovalRecordService 
{
    /**
     * 查询审批记录
     * 
     * @param recordId 审批记录主键
     * @return 审批记录
     */
    public SysApprovalRecord selectSysApprovalRecordByRecordId(Long recordId);

    /**
     * 查询审批记录列表
     * 
     * @param sysApprovalRecord 审批记录
     * @return 审批记录集合
     */
    public List<SysApprovalRecord> selectSysApprovalRecordList(SysApprovalRecord sysApprovalRecord);

    /**
     * 新增审批记录
     * 
     * @param sysApprovalRecord 审批记录
     * @return 结果
     */
    public int insertSysApprovalRecord(SysApprovalRecord sysApprovalRecord);

    /**
     * 修改审批记录
     * 
     * @param sysApprovalRecord 审批记录
     * @return 结果
     */
    public int updateSysApprovalRecord(SysApprovalRecord sysApprovalRecord);

    /**
     * 批量删除审批记录
     * 
     * @param recordIds 需要删除的审批记录主键集合
     * @return 结果
     */
    public int deleteSysApprovalRecordByRecordIds(Long[] recordIds);

    /**
     * 删除审批记录信息
     * 
     * @param recordId 审批记录主键
     * @return 结果
     */
    public int deleteSysApprovalRecordByRecordId(Long recordId);
}
