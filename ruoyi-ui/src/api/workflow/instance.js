import request from '@/utils/request'



// 查询审批实例详细
export function getInstance(instanceId) {
  return request({
    url: '/workflow/instance/' + instanceId,
    method: 'get'
  })
}



// 修改审批实例
export function updateInstance(data) {
  return request({
    url: '/workflow/instance',
    method: 'put',
    data: data
  })
}

// 删除审批实例
export function delInstance(instanceId) {
  return request({
    url: '/workflow/instance/' + instanceId,
    method: 'delete'
  })
}



// 查询审批实例列表
export function listInstance(query) {
  return request({
    url: '/system/instance/list',
    method: 'get',
    params: query
  })
}

// 发起审批
export function addInstance(data) {
  return request({
    url: '/system/instance',
    method: 'post',
    data: data
  })
}

// 审批操作（同意/驳回）
export function approveInstance(data) {
  return request({
    url: '/system/instance/approve',
    method: 'post',
    data: data
  })
}

// 查询审批记录
export function getRecord(instanceId) {
  return request({
    url: '/system/record/list/' + instanceId,
    method: 'get'
  })
}
