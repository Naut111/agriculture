import request from '@/utils/request'

// 查询第三次田间作物生长报告列表
export function listCropGrowthReportThird(query) {
  return request({
    url: '/agriculture/cropGrowthReportThird/list',
    method: 'get',
    params: query
  })
}

// 查询第三次田间作物生长报告详细
export function getCropGrowthReportThird(reportThirdId) {
  return request({
    url: '/agriculture/cropGrowthReportThird/' + reportThirdId,
    method: 'get'
  })
}

// 新增第三次田间作物生长报告
export function addCropGrowthReportThird(data) {
  return request({
    url: '/agriculture/cropGrowthReportThird',
    method: 'post',
    data: data
  })
}

// 修改第三次田间作物生长报告
export function updateCropGrowthReportThird(data) {
  return request({
    url: '/agriculture/cropGrowthReportThird',
    method: 'put',
    data: data
  })
}

// 删除第三次田间作物生长报告
export function delCropGrowthReportThird(reportThirdId) {
  return request({
    url: '/agriculture/cropGrowthReportThird/' + reportThirdId,
    method: 'delete'
  })
}
