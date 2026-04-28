import request from '@/utils/request'

// 查询审批实例列表
export function listInstance(query) {
  return request({
    url: '/workflow/instance/list',
    method: 'get',
    params: query
  })
}

// 查询审批实例详细
export function getInstance(instanceId) {
  return request({
    url: '/workflow/instance/' + instanceId,
    method: 'get'
  })
}

// 新增审批实例
export function addInstance(data) {
  return request({
    url: '/workflow/instance',
    method: 'post',
    data: data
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


// 查询审批记录（扩展接口，不冲突，可保留）
export function getRecord(instanceId) {
  return request({
    url: '/system/record/list/' + instanceId,
    method: 'get'
  })
}
