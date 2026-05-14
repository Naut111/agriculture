import request from '@/utils/request'

// 查询作物测产记录列表
export function listCropYieldRecord(query) {
  return request({
    url: '/agriculture/cropYieldRecord/list',
    method: 'get',
    params: query
  })
}

// 获取作物测产记录详细信息
export function getCropYieldRecord(yieldRecordId) {
  return request({
    url: '/agriculture/cropYieldRecord/' + yieldRecordId,
    method: 'get'
  })
}

// 新增作物测产记录
export function addCropYieldRecord(data) {
  return request({
    url: '/agriculture/cropYieldRecord',
    method: 'post',
    data: data
  })
}

// 修改作物测产记录
export function updateCropYieldRecord(data) {
  return request({
    url: '/agriculture/cropYieldRecord',
    method: 'put',
    data: data
  })
}

// 删除作物测产记录
export function delCropYieldRecord(yieldRecordId) {
  return request({
    url: '/agriculture/cropYieldRecord/' + yieldRecordId,
    method: 'delete'
  })
}
