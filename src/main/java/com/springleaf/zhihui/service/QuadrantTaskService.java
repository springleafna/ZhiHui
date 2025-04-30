package com.springleaf.zhihui.service;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.entity.QuadrantTask;

public interface QuadrantTaskService {
    Result<QuadrantTask> createTask(QuadrantTask task);
    Result<QuadrantTask> getTaskById(Integer taskId);
    Result<QuadrantTask> updateTask(QuadrantTask task);
    Result<Void> deleteTask(Integer taskId);
}