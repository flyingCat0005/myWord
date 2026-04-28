package com.ruoyi.workflow.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.workflow.mapper.SysApprovalRecordMapper;
import com.ruoyi.workflow.domain.SysApprovalRecord;
import com.ruoyi.workflow.service.ISysApprovalRecordService;

/**
 * 审批记录Service业务层处理
 * 
 * @author å¼ æµ·é¾
 * @date 2026-04-28
 */
@Service
public class SysApprovalRecordServiceImpl implements ISysApprovalRecordService 
{
    @Autowired
    private SysApprovalRecordMapper sysApprovalRecordMapper;

    /**
     * 查询审批记录
     * 
     * @param recordId 审批记录主键
     * @return 审批记录
     */
    @Override
    public SysApprovalRecord selectSysApprovalRecordByRecordId(Long recordId)
    {
        return sysApprovalRecordMapper.selectSysApprovalRecordByRecordId(recordId);
    }

    /**
     * 查询审批记录列表
     * 
     * @param sysApprovalRecord 审批记录
     * @return 审批记录
     */
    @Override
    public List<SysApprovalRecord> selectSysApprovalRecordList(SysApprovalRecord sysApprovalRecord)
    {
        return sysApprovalRecordMapper.selectSysApprovalRecordList(sysApprovalRecord);
    }

    /**
     * 新增审批记录
     * 
     * @param sysApprovalRecord 审批记录
     * @return 结果
     */
    @Override
    public int insertSysApprovalRecord(SysApprovalRecord sysApprovalRecord)
    {
        sysApprovalRecord.setCreateTime(DateUtils.getNowDate());
        return sysApprovalRecordMapper.insertSysApprovalRecord(sysApprovalRecord);
    }

    /**
     * 修改审批记录
     * 
     * @param sysApprovalRecord 审批记录
     * @return 结果
     */
    @Override
    public int updateSysApprovalRecord(SysApprovalRecord sysApprovalRecord)
    {
        return sysApprovalRecordMapper.updateSysApprovalRecord(sysApprovalRecord);
    }

    /**
     * 批量删除审批记录
     * 
     * @param recordIds 需要删除的审批记录主键
     * @return 结果
     */
    @Override
    public int deleteSysApprovalRecordByRecordIds(Long[] recordIds)
    {
        return sysApprovalRecordMapper.deleteSysApprovalRecordByRecordIds(recordIds);
    }

    /**
     * 删除审批记录信息
     * 
     * @param recordId 审批记录主键
     * @return 结果
     */
    @Override
    public int deleteSysApprovalRecordByRecordId(Long recordId)
    {
        return sysApprovalRecordMapper.deleteSysApprovalRecordByRecordId(recordId);
    }
}
