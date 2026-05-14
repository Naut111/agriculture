import request from '@/utils/request'

// 查询飞防作业列表
export function listAerialSpray(query) {
  return request({
    url: '/agriculture/aerialSpray/list',
    method: 'get',
    params: query
  })
}

// 查询飞防作业详细
export function getAerialSpray(aerialSprayId) {
  return request({
    url: '/agriculture/aerialSpray/' + aerialSprayId,
    method: 'get'
  })
}

// 新增飞防作业
export function addAerialSpray(data) {
  return request({
    url: '/agriculture/aerialSpray',
    method: 'post',
    data: data
  })
}

// 修改飞防作业
export function updateAerialSpray(data) {
  return request({
    url: '/agriculture/aerialSpray',
    method: 'put',
    data: data
  })
}

// 删除飞防作业
export function delAerialSpray(aerialSprayId) {
  return request({
    url: '/agriculture/aerialSpray/' + aerialSprayId,
    method: 'delete'
  })
}
