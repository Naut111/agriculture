import request from '@/utils/request'

// 查询第一次田间作物生长报告列表
export function listCropGrowthReportFirst(query) {
  return request({
    url: '/agriculture/cropGrowthReportFirst/list',
    method: 'get',
    params: query
  })
}

// 查询第一次田间作物生长报告详细
export function getCropGrowthReportFirst(reportFirstId) {
  return request({
    url: '/agriculture/cropGrowthReportFirst/' + reportFirstId,
    method: 'get'
  })
}

// 新增第一次田间作物生长报告
export function addCropGrowthReportFirst(data) {
  return request({
    url: '/agriculture/cropGrowthReportFirst',
    method: 'post',
    data: data
  })
}

// 修改第一次田间作物生长报告
export function updateCropGrowthReportFirst(data) {
  return request({
    url: '/agriculture/cropGrowthReportFirst',
    method: 'put',
    data: data
  })
}

// 删除第一次田间作物生长报告
export function delCropGrowthReportFirst(reportFirstId) {
  return request({
    url: '/agriculture/cropGrowthReportFirst/' + reportFirstId,
    method: 'delete'
  })
}
