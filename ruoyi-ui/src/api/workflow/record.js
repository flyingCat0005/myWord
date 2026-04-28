import request from '@/utils/request'

// 查询审批记录列表
export function listRecord(query) {
  return request({
    url: '/workflow/record/list',
    method: 'get',
    params: query
  })
}

// 查询审批记录详细
export function getRecord(recordId) {
  return request({
    url: '/workflow/record/' + recordId,
    method: 'get'
  })
}

// 新增审批记录
export function addRecord(data) {
  return request({
    url: '/workflow/record',
    method: 'post',
    data: data
  })
}

// 修改审批记录
export function updateRecord(data) {
  return request({
    url: '/workflow/record',
    method: 'put',
    data: data
  })
}

// 删除审批记录
export function delRecord(recordId) {
  return request({
    url: '/workflow/record/' + recordId,
    method: 'delete'
  })
}
