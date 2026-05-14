import request from '@/utils/request'

// 查询第二次田间作物生长报告列表
export function listCropGrowthReportSecond(query) {
  return request({
    url: '/agriculture/cropGrowthReportSecond/list',
    method: 'get',
    params: query
  })
}

// 查询第二次田间作物生长报告详细
export function getCropGrowthReportSecond(reportSecondId) {
  return request({
    url: '/agriculture/cropGrowthReportSecond/' + reportSecondId,
    method: 'get'
  })
}

// 新增第二次田间作物生长报告
export function addCropGrowthReportSecond(data) {
  return request({
    url: '/agriculture/cropGrowthReportSecond',
    method: 'post',
    data: data
  })
}

// 修改第二次田间作物生长报告
export function updateCropGrowthReportSecond(data) {
  return request({
    url: '/agriculture/cropGrowthReportSecond',
    method: 'put',
    data: data
  })
}

// 删除第二次田间作物生长报告
export function delCropGrowthReportSecond(reportSecondId) {
  return request({
    url: '/agriculture/cropGrowthReportSecond/' + reportSecondId,
    method: 'delete'
  })
}
