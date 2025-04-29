package com.springleaf.zhihui.mapper;

import com.springleaf.zhihui.domain.entity.QuadrantTask;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;


/**
 * @autor:CWJ
 * @time:2025/4/29
 **/




@Mapper
public interface QuadrantTaskMapper {
    // 插入任务
    int insert(QuadrantTask task);

    // 根据ID查询任务
    QuadrantTask selectById(@Param("taskId") Integer taskId);

    // 更新任务
    int update(QuadrantTask task);

    // 软删除任务
    int deleteById(@Param("taskId") Integer taskId);

}