import request from '@/utils/request'

// 查询第四次田间作物生长报告列表
export function listCropGrowthReportFourth(query) {
  return request({
    url: '/agriculture/cropGrowthReportFourth/list',
    method: 'get',
    params: query
  })
}

// 查询第四次田间作物生长报告详细
export function getCropGrowthReportFourth(reportFourthId) {
  return request({
    url: '/agriculture/cropGrowthReportFourth/' + reportFourthId,
    method: 'get'
  })
}

// 新增第四次田间作物生长报告
export function addCropGrowthReportFourth(data) {
  return request({
    url: '/agriculture/cropGrowthReportFourth',
    method: 'post',
    data: data
  })
}

// 修改第四次田间作物生长报告
export function updateCropGrowthReportFourth(data) {
  return request({
    url: '/agriculture/cropGrowthReportFourth',
    method: 'put',
    data: data
  })
}

// 删除第四次田间作物生长报告
export function delCropGrowthReportFourth(reportFourthId) {
  return request({
    url: '/agriculture/cropGrowthReportFourth/' + reportFourthId,
    method: 'delete'
  })
}
