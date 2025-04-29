package com.springleaf.zhihui.mapper;

import com.springleaf.zhihui.domain.entity.DailyTask;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

@Mapper
public interface DailyTaskMapper {

    /**
     * 根据用户ID和日期显示某天的完成的任务列表
     */
    List<DailyTask> listDailyTaskCompleted(@Param("userId") Integer userId, @Param("taskDate") Date taskDate);

    /**
     * 根据用户ID和日期显示某天未完成的任务列表
     */
    List<DailyTask> listDailyTaskNotCompleted(@Param("userId") Integer userId, @Param("taskDate") Date taskDate);

    /**
     * 新增每日任务
     * @param dailyTask 每日任务实体
     */
    int saveDailyTask(DailyTask dailyTask);

    /**
     * 更新每日任务状态为已完成
     */
    void updateDailyTaskCompleted(Integer dailyTaskId);

    /**
     * 删除每日任务
     */
    void deleteDailyTaskById(Integer dailyTaskId);

    /**
     * 修改每日任务信息
     */
    void updateDailyTaskById(@Param("title") String title, @Param("priority") Integer priority, @Param("startTime") Date startTime, @Param("dailyTaskId") Integer dailyTaskId);

    /**
     * 根据每日任务id查询每日任务
     */
    DailyTask getDailyTaskById(Integer dailyTaskId);
}
