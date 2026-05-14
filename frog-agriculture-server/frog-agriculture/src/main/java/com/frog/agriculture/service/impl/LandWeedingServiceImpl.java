package com.frog.agriculture.service.impl;

import java.util.List;
import com.frog.agriculture.mapper.LandWeedingMapper;
import com.frog.agriculture.domain.LandWeeding;
import com.frog.agriculture.service.ILandWeedingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.frog.common.utils.DateUtils;

/**
 * 除草作业 Service 业务层处理
 * 
 * @author nealtsiao
 * @date 2026-04-22
 */
@Service
public class LandWeedingServiceImpl implements ILandWeedingService 
{
    @Autowired
    private LandWeedingMapper landWeedingMapper;

    /**
     * 查询除草作业
     *
     * @param weedingId 除草作业主键
     * @return 除草作业
     */
    @Override
    public LandWeeding selectLandWeedingById(Long weedingId)
    {
        return landWeedingMapper.selectLandWeedingById(weedingId);
    }

    /**
     * 查询除草作业列表
     *
     * @param landWeeding 除草作业
     * @return 除草作业
     */
    @Override
    public List<LandWeeding> selectLandWeedingList(LandWeeding landWeeding)
    {
        return landWeedingMapper.selectLandWeedingList(landWeeding);
    }

    /**
     * 新增除草作业
     *
     * @param landWeeding 除草作业
     * @return 结果
     */
    @Override
    public int insertLandWeeding(LandWeeding landWeeding)
    {
        landWeeding.setCreateTime(DateUtils.getNowDate());
        return landWeedingMapper.insertLandWeeding(landWeeding);
    }

    /**
     * 修改除草作业
     *
     * @param landWeeding 除草作业
     * @return 结果
     */
    @Override
    public int updateLandWeeding(LandWeeding landWeeding)
    {
        landWeeding.setUpdateTime(DateUtils.getNowDate());
        return landWeedingMapper.updateLandWeeding(landWeeding);
    }

    /**
     * 批量删除除草作业
     *
     * @param weedingIds 需要删除的除草作业主键
     * @return 结果
     */
    @Override
    public int deleteLandWeedingByIds(Long[] weedingIds)
    {
        return landWeedingMapper.deleteLandWeedingByIds(weedingIds);
    }

    /**
     * 删除除草作业
     *
     * @param weedingId 除草作业主键
     * @return 结果
     */
    @Override
    public int deleteLandWeedingById(Long weedingId)
    {
        return landWeedingMapper.deleteLandWeedingById(weedingId);
    }
}
