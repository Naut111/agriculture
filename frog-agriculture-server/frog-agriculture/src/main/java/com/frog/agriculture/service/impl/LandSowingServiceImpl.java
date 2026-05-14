package com.frog.agriculture.service.impl;

import java.util.List;
import com.frog.common.utils.DateUtils;
import com.frog.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.frog.agriculture.mapper.LandSowingMapper;
import com.frog.agriculture.domain.LandSowing;
import com.frog.agriculture.service.ILandSowingService;

/**
 * 播种信息 Service 业务层处理
 * 
 * @author nealtsiao
 * @date 2026-04-21
 */
@Service
public class LandSowingServiceImpl implements ILandSowingService 
{
    @Autowired
    private LandSowingMapper landSowingMapper;

    /**
     * 查询播种信息
     * 
     * @param sowingId 播种 ID
     * @return 播种信息
     */
    @Override
    public LandSowing selectLandSowingById(Long sowingId)
    {
        return landSowingMapper.selectLandSowingById(sowingId);
    }

    /**
     * 查询播种信息列表
     * 
     * @param landSowing 播种信息
     * @return 播种信息
     */
    @Override
    public List<LandSowing> selectLandSowingList(LandSowing landSowing)
    {
        return landSowingMapper.selectLandSowingList(landSowing);
    }

    /**
     * 新增播种信息
     * 
     * @param landSowing 播种信息
     * @return 结果
     */
    @Override
    public int insertLandSowing(LandSowing landSowing)
    {
        landSowing.setCreateTime(DateUtils.getNowDate());
        landSowing.setCreateBy(SecurityUtils.getUsername());
        return landSowingMapper.insertLandSowing(landSowing);
    }

    /**
     * 修改播种信息
     * 
     * @param landSowing 播种信息
     * @return 结果
     */
    @Override
    public int updateLandSowing(LandSowing landSowing)
    {
        landSowing.setUpdateTime(DateUtils.getNowDate());
        landSowing.setUpdateBy(SecurityUtils.getUsername());
        return landSowingMapper.updateLandSowing(landSowing);
    }

    /**
     * 批量删除播种信息
     * 
     * @param sowingIds 需要删除的播种 ID
     * @return 结果
     */
    @Override
    public int deleteLandSowingByIds(Long[] sowingIds)
    {
        for (Long sowingId : sowingIds)
        {
            landSowingMapper.deleteLandSowingById(sowingId);
        }
        return sowingIds.length;
    }

    /**
     * 删除播种信息
     * 
     * @param sowingId 播种 ID
     * @return 结果
     */
    @Override
    public int deleteLandSowingById(Long sowingId)
    {
        return landSowingMapper.deleteLandSowingById(sowingId);
    }
}
