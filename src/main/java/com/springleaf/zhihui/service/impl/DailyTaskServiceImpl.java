package com.springleaf.zhihui.service.impl;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.dto.DailyTaskDTO;
import com.springleaf.zhihui.domain.entity.DailyTask;
import com.springleaf.zhihui.mapper.DailyTaskMapper;
import com.springleaf.zhihui.service.DailyTaskService;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class DailyTaskServiceImpl implements DailyTaskService {
    @Resource
    private DailyTaskMapper dailyTaskMapper;

    @Override
    public Result<Void> saveDailyTask(DailyTaskDTO dailyTaskDTO) {
        DailyTask dailyTask = new DailyTask();
        BeanUtils.copyProperties(dailyTaskDTO, dailyTask);
        dailyTaskMapper.saveDailyTask(dailyTask);
        return Result.success();
    }

    @Override
    public Result<List<DailyTask>> listDailyTaskByUserId(Integer userId, Date taskDate) {
        // 检查 userId 和 taskDate 是否都为空
        if (userId == null || taskDate == null) {
            return Result.error("用户Id和任务日期不能为空！");
        }
        List<DailyTask> dailyTasks = dailyTaskMapper.listDailyTaskByUserId(userId, taskDate);

        // 检查数据库操作是否返回了空的结果
        if (dailyTasks == null) {
            return Result.error("未找到相关任务！");
        }

        return Result.success(dailyTasks);
    }


    @Override
    public Result<Void> updateDailyTaskCompleted(Integer dailyTaskId) {
        if (dailyTaskId == null) {
            return Result.error("每日任务Id不能为空！");
        }
        dailyTaskMapper.updateDailyTaskCompleted(dailyTaskId);
        return Result.success();
    }

    @Override
    public Result<Void> deleteDailyTaskById(Integer dailyTaskId) {
        if (dailyTaskId == null) {
            return Result.error("每日任务Id不能为空！");
        }
        DailyTask dailyTask = dailyTaskMapper.getDailyTaskById(dailyTaskId);
        if (dailyTask == null) {
            return Result.error("该每日任务不存在！");
        }
        dailyTaskMapper.deleteDailyTaskById(dailyTaskId);
        return Result.success();
    }

    @Override
    public Result<Void> updateDailyTaskById(String title, Integer priority, Date startTime, Integer dailyTaskId) {
        if (dailyTaskId == null) {
            return Result.error("每日任务Id不能为空！");
        }
        dailyTaskMapper.updateDailyTaskById(title, priority, startTime, dailyTaskId);
        return Result.success();
    }
}
