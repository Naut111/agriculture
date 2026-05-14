package com.frog.agriculture.mapper;

import com.frog.agriculture.domain.LandWeeding;
import java.util.List;

/**
 * 除草作业 Mapper 接口
 * 
 * @author nealtsiao
 * @date 2026-04-22
 */
public interface LandWeedingMapper 
{
    /**
     * 查询除草作业
     *
     * @param weedingId 除草作业主键
     * @return 除草作业
     */
    public LandWeeding selectLandWeedingById(Long weedingId);

    /**
     * 查询除草作业列表
     * 
     * @param landWeeding 除草作业
     * @return 除草作业集合
     */
    public List<LandWeeding> selectLandWeedingList(LandWeeding landWeeding);

    /**
     * 新增除草作业
     * 
     * @param landWeeding 除草作业
     * @return 结果
     */
    public int insertLandWeeding(LandWeeding landWeeding);

    /**
     * 修改除草作业
     * 
     * @param landWeeding 除草作业
     * @return 结果
     */
    public int updateLandWeeding(LandWeeding landWeeding);

    /**
     * 删除除草作业
     * 
     * @param weedingId 除草作业主键
     * @return 结果
     */
    public int deleteLandWeedingById(Long weedingId);

    /**
     * 批量删除除草作业
     * 
     * @param weedingIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLandWeedingByIds(Long[] weedingIds);
}
