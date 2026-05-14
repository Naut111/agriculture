import request from '@/utils/request'

// 查询种植计划列表
export function listPlantPlan(query) {
  return request({
    url: '/agriculture/plantPlan/list',
    method: 'get',
    params: query
  })
}

// 查询种植计划详细
export function getPlantPlan(planId) {
  return request({
    url: '/agriculture/plantPlan/' + planId,
    method: 'get'
  })
}

// 新增种植计划
export function addPlantPlan(data) {
  return request({
    url: '/agriculture/plantPlan',
    method: 'post',
    data: data
  })
}

// 修改种植计划
export function updatePlantPlan(data) {
  return request({
    url: '/agriculture/plantPlan',
    method: 'put',
    data: data
  })
}

// 删除种植计划
export function delPlantPlan(planId) {
  return request({
    url: '/agriculture/plantPlan/' + planId,
    method: 'delete'
  })
}
