package com.springleaf.zhihui.service;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.quadrant.QuadrantTaskDTO;
import com.springleaf.zhihui.model.entity.QuadrantTask;
import com.springleaf.zhihui.model.vo.quadrant.QuadrantTaskVO;

import java.util.List;

public interface QuadrantTaskService {
    Result<Void> createTask(QuadrantTaskDTO quadrantTaskDTO);
    Result<QuadrantTask> getTaskById(Integer taskId);
    Result<QuadrantTask> updateTask(QuadrantTask task);
    Result<Void> deleteTask(Integer taskId);

    Result<List<QuadrantTaskVO>> getAllQuadrantTask();

    Result<Void> updateToCompleted(Integer quadrantTaskId);

    Result<Integer> countAllTask();
}