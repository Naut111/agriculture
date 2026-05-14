import request from '@/utils/request'

// 查询深松信息列表
export function listSubsoiling(query) {
  return request({
    url: '/agriculture/subsoiling/list',
    method: 'get',
    params: query
  })
}

// 查询深松信息详细
export function getSubsoiling(subsoilingId) {
  return request({
    url: '/agriculture/subsoiling/' + subsoilingId,
    method: 'get'
  })
}

// 新增深松信息
export function addSubsoiling(data) {
  return request({
    url: '/agriculture/subsoiling',
    method: 'post',
    data: data
  })
}

// 修改深松信息
export function updateSubsoiling(data) {
  return request({
    url: '/agriculture/subsoiling',
    method: 'put',
    data: data
  })
}

// 删除深松信息
export function delSubsoiling(subsoilingId) {
  return request({
    url: '/agriculture/subsoiling/' + subsoilingId,
    method: 'delete'
  })
}
