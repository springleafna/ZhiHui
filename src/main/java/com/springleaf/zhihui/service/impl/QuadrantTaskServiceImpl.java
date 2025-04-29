package com.springleaf.zhihui.service.impl;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.entity.QuadrantTask;
import com.springleaf.zhihui.mapper.QuadrantTaskMapper;
import com.springleaf.zhihui.service.QuadrantTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;


/**
 * @autor:CWJ
 * @time:2025/4/29
 **/



@Service
public class QuadrantTaskServiceImpl implements QuadrantTaskService {

    @Autowired
    private QuadrantTaskMapper taskMapper;

    @Override
    public Result<QuadrantTask> createTask(QuadrantTask task) {
        // 校验用户是否存在（需补充用户服务依赖）
        // if (userService.getUserInfo(task.getUserId()) == null) {
        //     return Result.error("用户不存在");
        // }

        // 设置默认时间和删除标记
        task.setCreateTime(new Date());
        task.setUpdateTime(new Date());
        task.setDeleted(0);

        int result = taskMapper.insert(task);
        if (result > 0) {
            return Result.success(task);
        }
        return Result.error("创建任务失败");
    }

    @Override
    public Result<QuadrantTask> getTaskById(Integer taskId) {
        QuadrantTask task = taskMapper.selectById(taskId);
        if (task == null || task.getDeleted() == 1) {
            return Result.error("任务不存在或已被删除");
        }
        return Result.success(task);
    }

    @Override
    public Result<QuadrantTask> updateTask(QuadrantTask task) {
        QuadrantTask existingTask = taskMapper.selectById(task.getQuadrantTaskId());
        if (existingTask == null || existingTask.getDeleted() == 1) {
            return Result.error("任务不存在或已被删除");
        }

        // 更新必要字段
        task.setUpdateTime(new Date());
        int result = taskMapper.update(task);
        if (result > 0) {
            return Result.success(taskMapper.selectById(task.getQuadrantTaskId()));
        }
        return Result.error("更新任务失败");
    }

    @Override
    public Result<Void> deleteTask(Integer taskId) {
        QuadrantTask task = taskMapper.selectById(taskId);
        if (task == null || task.getDeleted() == 1) {
            return Result.error("任务不存在或已被删除");
        }

        int result = taskMapper.deleteById(taskId);
        if (result > 0) {
            return Result.success();
        }
        return Result.error("删除任务失败");
    }
}