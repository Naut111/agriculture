import request from '@/utils/request'

// 查询除草作业列表
export function listWeeding(query) {
  return request({
    url: '/agriculture/weeding/list',
    method: 'get',
    params: query
  })
}

// 查询除草作业详细
export function getWeeding(weedingId) {
  return request({
    url: '/agriculture/weeding/' + weedingId,
    method: 'get'
  })
}

// 新增除草作业
export function addWeeding(data) {
  return request({
    url: '/agriculture/weeding',
    method: 'post',
    data: data
  })
}

// 修改除草作业
export function updateWeeding(data) {
  return request({
    url: '/agriculture/weeding',
    method: 'put',
    data: data
  })
}

// 删除除草作业
export function delWeeding(weedingId) {
  return request({
    url: '/agriculture/weeding/' + weedingId,
    method: 'delete'
  })
}
