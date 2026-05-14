package com.frog.agriculture.service.impl;

import java.util.List;
import com.frog.agriculture.domain.LandAerialSpray;
import com.frog.agriculture.mapper.LandAerialSprayMapper;
import com.frog.agriculture.service.ILandAerialSprayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.frog.common.utils.DateUtils;

/**
 * 飞防作业 Service 业务层处理
 * 
 * @author nealtsiao
 * @date 2026-04-22
 */
@Service
public class LandAerialSprayServiceImpl implements ILandAerialSprayService 
{
    @Autowired
    private LandAerialSprayMapper landAerialSprayMapper;

    /**
     * 查询飞防作业
     * 
     * @param aerialSprayId 飞防作业 ID
     * @return 飞防作业
     */
    @Override
    public LandAerialSpray selectLandAerialSprayById(Long aerialSprayId)
    {
        return landAerialSprayMapper.selectLandAerialSprayById(aerialSprayId);
    }

    /**
     * 查询飞防作业列表
     * 
     * @param landAerialSpray 飞防作业
     * @return 飞防作业
     */
    @Override
    public List<LandAerialSpray> selectLandAerialSprayList(LandAerialSpray landAerialSpray)
    {
        return landAerialSprayMapper.selectLandAerialSprayList(landAerialSpray);
    }

    /**
     * 新增飞防作业
     * 
     * @param landAerialSpray 飞防作业
     * @return 结果
     */
    @Override
    public int insertLandAerialSpray(LandAerialSpray landAerialSpray)
    {
        landAerialSpray.setCreateTime(DateUtils.getNowDate());
        return landAerialSprayMapper.insertLandAerialSpray(landAerialSpray);
    }

    /**
     * 修改飞防作业
     * 
     * @param landAerialSpray 飞防作业
     * @return 结果
     */
    @Override
    public int updateLandAerialSpray(LandAerialSpray landAerialSpray)
    {
        landAerialSpray.setUpdateTime(DateUtils.getNowDate());
        return landAerialSprayMapper.updateLandAerialSpray(landAerialSpray);
    }

    /**
     * 批量删除飞防作业
     * 
     * @param aerialSprayIds 需要删除的飞防作业 ID
     * @return 结果
     */
    @Override
    public int deleteLandAerialSprayByIds(Long[] aerialSprayIds)
    {
        return landAerialSprayMapper.deleteLandAerialSprayByIds(aerialSprayIds);
    }

    /**
     * 删除飞防作业信息
     * 
     * @param aerialSprayId 飞防作业 ID
     * @return 结果
     */
    @Override
    public int deleteLandAerialSprayById(Long aerialSprayId)
    {
        return landAerialSprayMapper.deleteLandAerialSprayById(aerialSprayId);
    }
}
