package com.frog.agriculture.service.impl;

import java.util.List;
import com.frog.agriculture.mapper.LandSubsoilingMapper;
import com.frog.agriculture.domain.LandSubsoiling;
import com.frog.agriculture.service.ILandSubsoilingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.frog.common.utils.DateUtils;

/**
 * 深松信息 Service 业务层处理
 * 
 * @author nealtsiao
 * @date 2026-04-22
 */
@Service
public class LandSubsoilingServiceImpl implements ILandSubsoilingService 
{
    @Autowired
    private LandSubsoilingMapper landSubsoilingMapper;

    /**
     * 查询深松信息
     *
     * @param subsoilingId 深松信息主键
     * @return 深松信息
     */
    @Override
    public LandSubsoiling selectLandSubsoilingById(Long subsoilingId)
    {
        return landSubsoilingMapper.selectLandSubsoilingById(subsoilingId);
    }

    /**
     * 查询深松信息列表
     *
     * @param landSubsoiling 深松信息
     * @return 深松信息
     */
    @Override
    public List<LandSubsoiling> selectLandSubsoilingList(LandSubsoiling landSubsoiling)
    {
        return landSubsoilingMapper.selectLandSubsoilingList(landSubsoiling);
    }

    /**
     * 新增深松信息
     *
     * @param landSubsoiling 深松信息
     * @return 结果
     */
    @Override
    public int insertLandSubsoiling(LandSubsoiling landSubsoiling)
    {
        landSubsoiling.setCreateTime(DateUtils.getNowDate());
        return landSubsoilingMapper.insertLandSubsoiling(landSubsoiling);
    }

    /**
     * 修改深松信息
     *
     * @param landSubsoiling 深松信息
     * @return 结果
     */
    @Override
    public int updateLandSubsoiling(LandSubsoiling landSubsoiling)
    {
        landSubsoiling.setUpdateTime(DateUtils.getNowDate());
        return landSubsoilingMapper.updateLandSubsoiling(landSubsoiling);
    }

    /**
     * 批量删除深松信息
     *
     * @param subsoilingIds 需要删除的深松信息主键
     * @return 结果
     */
    @Override
    public int deleteLandSubsoilingByIds(Long[] subsoilingIds)
    {
        return landSubsoilingMapper.deleteLandSubsoilingByIds(subsoilingIds);
    }

    /**
     * 删除深松信息
     *
     * @param subsoilingId 深松信息主键
     * @return 结果
     */
    @Override
    public int deleteLandSubsoilingById(Long subsoilingId)
    {
        return landSubsoilingMapper.deleteLandSubsoilingById(subsoilingId);
    }
}
