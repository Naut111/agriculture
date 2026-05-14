import request from '@/utils/request'

// 查询播种信息列表
export function listSowing(query) {
  return request({
    url: '/agriculture/sowing/list',
    method: 'get',
    params: query
  })
}

// 查询播种信息详细
export function getSowing(sowingId) {
  return request({
    url: '/agriculture/sowing/' + sowingId,
    method: 'get'
  })
}

// 新增播种信息
export function addSowing(data) {
  return request({
    url: '/agriculture/sowing',
    method: 'post',
    data: data
  })
}

// 修改播种信息
export function updateSowing(data) {
  return request({
    url: '/agriculture/sowing',
    method: 'put',
    data: data
  })
}

// 删除播种信息
export function delSowing(sowingId) {
  return request({
    url: '/agriculture/sowing/' + sowingId,
    method: 'delete'
  })
}
