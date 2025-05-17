package com.springleaf.zhihui.mapper;

import com.springleaf.zhihui.model.entity.DailyTask;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

@Mapper
public interface DailyTaskMapper {

    /**
     * 根据用户ID和日期显示某天的完成的任务列表
     */
    List<DailyTask> listDailyTaskCompleted(@Param("userId") Long userId, @Param("taskDate") Date taskDate);

    /**
     * 根据用户ID和日期显示某天未完成的任务列表
     */
    List<DailyTask> listDailyTaskNotCompleted(@Param("userId") Long userId, @Param("taskDate") Date taskDate);

    /**
     * 新增每日任务
     */
    int saveDailyTask(DailyTask dailyTask);

    /**
     * 更新每日任务状态为已完成
     */
    void updateDailyTaskCompleted(@Param("dailyTaskId") Integer dailyTaskId, @Param("completed") Integer completed);

    /**
     * 删除每日任务
     */
    void deleteDailyTaskById(Integer dailyTaskId);

    /**
     * 修改每日任务信息
     */
    void updateDailyTaskById(DailyTask dailyTask);

    /**
     * 根据每日任务id查询每日任务
     */
    DailyTask getDailyTaskById(Integer dailyTaskId);

    /**
     * 根据用户id查询每日任务数量
     */
    Integer countDailyTaskByUserId(Long userId);

    /**
     * 获取用户某天的每日任务数量
     */
    Integer countDailyTask(Long userId, Date taskDate);

    /**
     * 批量插入每日任务
     */
    void saveDailyTaskList(List<DailyTask> dailyTaskList);
}
