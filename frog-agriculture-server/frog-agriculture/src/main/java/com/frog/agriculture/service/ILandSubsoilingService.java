package com.frog.agriculture.service;

import com.frog.agriculture.domain.LandSubsoiling;
import java.util.List;

/**
 * 深松信息 Service 接口
 * 
 * @author nealtsiao
 * @date 2026-04-22
 */
public interface ILandSubsoilingService 
{
    /**
     * 查询深松信息
     *
     * @param subsoilingId 深松信息主键
     * @return 深松信息
     */
    public LandSubsoiling selectLandSubsoilingById(Long subsoilingId);

    /**
     * 查询深松信息列表
     *
     * @param landSubsoiling 深松信息
     * @return 深松信息集合
     */
    public List<LandSubsoiling> selectLandSubsoilingList(LandSubsoiling landSubsoiling);

    /**
     * 新增深松信息
     *
     * @param landSubsoiling 深松信息
     * @return 结果
     */
    public int insertLandSubsoiling(LandSubsoiling landSubsoiling);

    /**
     * 修改深松信息
     *
     * @param landSubsoiling 深松信息
     * @return 结果
     */
    public int updateLandSubsoiling(LandSubsoiling landSubsoiling);

    /**
     * 批量删除深松信息
     *
     * @param subsoilingIds 需要删除的深松信息主键集合
     * @return 结果
     */
    public int deleteLandSubsoilingByIds(Long[] subsoilingIds);

    /**
     * 删除深松信息
     *
     * @param subsoilingId 深松信息主键
     * @return 结果
     */
    public int deleteLandSubsoilingById(Long subsoilingId);
}
