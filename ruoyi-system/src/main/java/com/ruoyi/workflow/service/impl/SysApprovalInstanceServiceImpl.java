package com.ruoyi.workflow.service.impl;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;

import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.workflow.domain.SysApprovalNode;
import com.ruoyi.workflow.domain.SysApprovalRecord;
import com.ruoyi.workflow.mapper.SysApprovalNodeMapper;
import com.ruoyi.workflow.mapper.SysApprovalRecordMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.workflow.mapper.SysApprovalInstanceMapper;
import com.ruoyi.workflow.domain.SysApprovalInstance;
import com.ruoyi.workflow.service.ISysApprovalInstanceService;

/**
 * 审批实例Service业务层处理
 * 
 * @author å¼ æµ·é¾
 * @date 2026-04-28
 */
@Service
public class SysApprovalInstanceServiceImpl implements ISysApprovalInstanceService 
{
    @Autowired
    private SysApprovalInstanceMapper sysApprovalInstanceMapper;
    @Autowired
    private SysApprovalInstanceMapper instanceMapper;
    @Autowired
    private SysApprovalNodeMapper nodeMapper;
    @Autowired
    private SysApprovalRecordMapper recordMapper;

    /**
     * 发起审批：自动绑定第一个审批节点
     */
    @Override
    public int insertSysApprovalInstance(SysApprovalInstance instance) {
        // 获取当前登录用户（若依SecurityUtils）
        LoginUser loginUser = SecurityUtils.getLoginUser();
        SysUser user = loginUser.getUser();

        // 填充申请人信息
        instance.setApplyUserId(user.getUserId());
        instance.setApplyUserName(user.getNickName());
        instance.setApplyDeptId(user.getDeptId());
        instance.setStatus(1); // 审批中

        // 获取流程第一个节点
        List<SysApprovalNode> nodeList = nodeMapper.selectSysApprovalNodeListByFlowId(instance.getFlowId());
        if (!nodeList.isEmpty()) {
            SysApprovalNode firstNode = nodeList.stream()
                    // 修复：专门针对Long类型排序
                    .sorted(Comparator.comparingLong(SysApprovalNode::getNodeSort))
                    .findFirst().get();
            instance.setCurrentNodeId(firstNode.getNodeId());
            instance.setCurrentNodeName(firstNode.getNodeName());
        }

        instance.setCreateTime(DateUtils.getNowDate());
        instance.setCreateBy(user.getUserName());
        return instanceMapper.insertSysApprovalInstance(instance);
    }

    /**
     * 审批操作（同意/驳回）
     */
    @Override
    public int approve(SysApprovalRecord record) {
        // 1. 校验审批实例是否存在
        SysApprovalInstance instance = instanceMapper.selectSysApprovalInstanceByInstanceId(record.getInstanceId());
        if (instance == null) throw new RuntimeException("审批实例不存在");

        // 2. 校验当前节点是否匹配
        if (!Objects.equals(instance.getCurrentNodeId(), record.getNodeId())) {
            throw new RuntimeException("非当前待审批节点，无法操作");
        }

        // 3. 保存审批记录
        LoginUser loginUser = SecurityUtils.getLoginUser();
        SysUser user = loginUser.getUser();
        record.setApproveUserId(user.getUserId());
        record.setApproveUserName(user.getNickName());
        recordMapper.insertSysApprovalRecord(record);

        // 4. 更新实例状态（驳回/同意流转）
        if (record.getApproveResult() == 2) {
            // 驳回：实例状态改为「已驳回」
            instance.setStatus(3);
            instance.setFinishTime(DateUtils.getNowDate());
        } else if (record.getApproveResult() == 1) {
            // 同意：查找下一个节点
            List<SysApprovalNode> nodeList = nodeMapper.selectSysApprovalNodeListByFlowId(instance.getFlowId());
            // 修复：使用 Long.compare 处理Long类型排序，解决类型转换错误
            List<SysApprovalNode> sortedNodes = nodeList.stream()
                    .sorted((n1, n2) -> Long.compare(n1.getNodeSort(), n2.getNodeSort()))
                    .toList();

            int currentIdx = sortedNodes.stream().map(SysApprovalNode::getNodeId)
                    .toList().indexOf(record.getNodeId());

            if (currentIdx == sortedNodes.size() - 1) {
                // 最后一个节点：实例状态改为「已通过」
                instance.setStatus(2);
                instance.setFinishTime(DateUtils.getNowDate());
                instance.setCurrentNodeId(0L);
                instance.setCurrentNodeName("");
            } else {
                // 非最后节点：切换到下一个节点
                SysApprovalNode nextNode = sortedNodes.get(currentIdx + 1);
                instance.setCurrentNodeId(nextNode.getNodeId());
                instance.setCurrentNodeName(nextNode.getNodeName());
            }
        }
        return instanceMapper.updateSysApprovalInstance(instance);
    }
    /**
     * 查询审批实例
     * 
     * @param instanceId 审批实例主键
     * @return 审批实例
     */
    @Override
    public SysApprovalInstance selectSysApprovalInstanceByInstanceId(Long instanceId)
    {
        return sysApprovalInstanceMapper.selectSysApprovalInstanceByInstanceId(instanceId);
    }

    /**
     * 查询审批实例列表
     * 
     * @param sysApprovalInstance 审批实例
     * @return 审批实例
     */
    @Override
    public List<SysApprovalInstance> selectSysApprovalInstanceList(SysApprovalInstance sysApprovalInstance)
    {
        return sysApprovalInstanceMapper.selectSysApprovalInstanceList(sysApprovalInstance);
    }

    /**
     * 新增审批实例
     * 
     * @param sysApprovalInstance 审批实例
     * @return 结果
     */
//    @Override
//    public int insertSysApprovalInstance(SysApprovalInstance sysApprovalInstance)
//    {
//        sysApprovalInstance.setCreateTime(DateUtils.getNowDate());
//        return sysApprovalInstanceMapper.insertSysApprovalInstance(sysApprovalInstance);
//    }

    /**
     * 修改审批实例
     * 
     * @param sysApprovalInstance 审批实例
     * @return 结果
     */
    @Override
    public int updateSysApprovalInstance(SysApprovalInstance sysApprovalInstance)
    {
        sysApprovalInstance.setUpdateTime(DateUtils.getNowDate());
        return sysApprovalInstanceMapper.updateSysApprovalInstance(sysApprovalInstance);
    }

    /**
     * 批量删除审批实例
     * 
     * @param instanceIds 需要删除的审批实例主键
     * @return 结果
     */
    @Override
    public int deleteSysApprovalInstanceByInstanceIds(Long[] instanceIds)
    {
        return sysApprovalInstanceMapper.deleteSysApprovalInstanceByInstanceIds(instanceIds);
    }

    /**
     * 删除审批实例信息
     * 
     * @param instanceId 审批实例主键
     * @return 结果
     */
    @Override
    public int deleteSysApprovalInstanceByInstanceId(Long instanceId)
    {
        return sysApprovalInstanceMapper.deleteSysApprovalInstanceByInstanceId(instanceId);
    }
}
