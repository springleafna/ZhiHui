package com.springleaf.zhihui.service;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.dto.DailyTaskDTO;
import com.springleaf.zhihui.domain.dto.DailyTaskUpdateDTO;
import com.springleaf.zhihui.domain.entity.DailyTask;
import com.springleaf.zhihui.domain.vo.DailyTaskListVO;
import org.apache.ibatis.annotations.Param;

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
    Result<DailyTaskListVO> listDailyTaskByUserId(Integer userId, Date taskDate);

    /**
     * 更新每日任务状态为已完成
     */
    Result<Void> updateDailyTaskCompleted(Integer dailyTaskId);

    /**
     * 删除每日任务
     */
    Result<Void> deleteDailyTaskById(Integer dailyTaskId);

    /**
     * 修改每日任务信息
     */
    Result<Void> updateDailyTaskById(DailyTaskUpdateDTO dailyTaskUpdateDTO);
}
