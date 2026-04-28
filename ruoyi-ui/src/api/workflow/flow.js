import request from '@/utils/request'

// 查询审批流程定义列表
export function listFlow(query) {
  return request({
    url: '/workflow/flow/list',
    method: 'get',
    params: query
  })
}

// 查询审批流程定义详细
export function getFlow(flowId) {
  return request({
    url: '/workflow/flow/' + flowId,
    method: 'get'
  })
}

// 新增审批流程定义
export function addFlow(data) {
  return request({
    url: '/workflow/flow',
    method: 'post',
    data: data
  })
}

// 修改审批流程定义
export function updateFlow(data) {
  return request({
    url: '/workflow/flow',
    method: 'put',
    data: data
  })
}

// 删除审批流程定义
export function delFlow(flowId) {
  return request({
    url: '/workflow/flow/' + flowId,
    method: 'delete'
  })
}
