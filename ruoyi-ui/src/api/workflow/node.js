import request from '@/utils/request'

// 查询审批节点列表
export function listNode(query) {
  return request({
    url: '/workflow/node/list',
    method: 'get',
    params: query
  })
}

// 查询审批节点详细
export function getNode(nodeId) {
  return request({
    url: '/workflow/node/' + nodeId,
    method: 'get'
  })
}

// 新增审批节点
export function addNode(data) {
  return request({
    url: '/workflow/node',
    method: 'post',
    data: data
  })
}

// 修改审批节点
export function updateNode(data) {
  return request({
    url: '/workflow/node',
    method: 'put',
    data: data
  })
}

// 删除审批节点
export function delNode(nodeId) {
  return request({
    url: '/workflow/node/' + nodeId,
    method: 'delete'
  })
}
