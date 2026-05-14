import request from '@/utils/request'

// 查询中耕追肥列表
export function listTillageFertilization(query) {
  return request({
    url: '/agriculture/tillageFertilization/list',
    method: 'get',
    params: query
  })
}

// 查询中耕追肥详细
export function getTillageFertilization(tillageFertilizationId) {
  return request({
    url: '/agriculture/tillageFertilization/' + tillageFertilizationId,
    method: 'get'
  })
}

// 新增中耕追肥
export function addTillageFertilization(data) {
  return request({
    url: '/agriculture/tillageFertilization',
    method: 'post',
    data: data
  })
}

// 修改中耕追肥
export function updateTillageFertilization(data) {
  return request({
    url: '/agriculture/tillageFertilization',
    method: 'put',
    data: data
  })
}

// 删除中耕追肥
export function delTillageFertilization(tillageFertilizationId) {
  return request({
    url: '/agriculture/tillageFertilization/' + tillageFertilizationId,
    method: 'delete'
  })
}
