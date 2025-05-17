package com.springleaf.zhihui.service;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.dailyTask.DailyTaskDTO;
import com.springleaf.zhihui.model.dto.dailyTask.DailyTaskUpdateDTO;
import com.springleaf.zhihui.model.dto.task.DailyTaskJsonDTO;
import com.springleaf.zhihui.model.vo.dailyTask.DailyTaskListVO;

import java.util.Date;
import java.util.List;

public interface DailyTaskService {
    /**
     * 新增每日任务
     */
    Result<Void> saveDailyTask(DailyTaskDTO dailyTaskDTO);

    /**
     * 根据用户ID和日期显示今天的任务列表
     */
    Result<DailyTaskListVO> listDailyTaskByUserId(Date taskDate);

    /**
     * 更新每日任务状态为已完成
     */
    Result<Void> updateDailyTaskCompleted(Integer dailyTaskId, Integer completed);

    /**
     * 删除每日任务
     */
    Result<Void> deleteDailyTaskById(Integer dailyTaskId);

    /**
     * 修改每日任务信息
     */
    Result<Void> updateDailyTaskById(DailyTaskUpdateDTO dailyTaskUpdateDTO);

    /**
     * 根据用户ID查询每日任务数量
     */
    Result<Integer> countDailyTaskByUserId();

    /**
     * 根据AI生成JSON创建每日任务
     */
    void saveDailyTaskByAI(List<DailyTaskJsonDTO> dailyTask);
}
