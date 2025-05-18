package com.springleaf.zhihui.mapper;

import com.springleaf.zhihui.model.entity.QuadrantTask;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;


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

    /**
     * 根据用户Id查找所有四象限任务
     */
    List<QuadrantTask> selectTaskListByUserId(Long userId);

    /**
     * 将该四象限任务更新为已完成
     */
    void updateToCompleted(Integer quadrantTaskId);

    /**
     * 获取用户所有未完成象限任务数
     */
    int countAllTask(Long userId);
}