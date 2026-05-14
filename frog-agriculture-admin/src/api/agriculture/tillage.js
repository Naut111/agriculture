import request from '@/utils/request'

// 查询整地信息列表
export function listTillage(query) {
  return request({
    url: '/agriculture/tillage/list',
    method: 'get',
    params: query
  })
}

// 根据地块 ID 查询整地信息
export function getTillageByLandId(landId) {
  return request({
    url: '/agriculture/tillage/getByLandId/' + landId,
    method: 'get'
  })
}

// 查询整地信息详细
export function getTillage(tillageId) {
  return request({
    url: '/agriculture/tillage/' + tillageId,
    method: 'get'
  })
}

// 新增整地信息
export function addTillage(data) {
  return request({
    url: '/agriculture/tillage',
    method: 'post',
    data: data
  })
}

// 修改整地信息
export function updateTillage(data) {
  return request({
    url: '/agriculture/tillage',
    method: 'put',
    data: data
  })
}

// 删除整地信息
export function delTillage(tillageId) {
  return request({
    url: '/agriculture/tillage/' + tillageId,
    method: 'delete'
  })
}
