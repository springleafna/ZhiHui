package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.entity.QuadrantTask;
import com.springleaf.zhihui.service.QuadrantTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


/**
 * @autor:CWJ
 * @time:2025/4/29
 **/



@RestController
@RequestMapping("/api/quadrant-task")
public class QuadrantTaskController {

    @Autowired
    private QuadrantTaskService taskService;

    @PostMapping
    public Result<QuadrantTask> createTask(@RequestBody QuadrantTask task) {
        return taskService.createTask(task);
    }

    @GetMapping("/{taskId}")
    public Result<QuadrantTask> getTaskById(@PathVariable Integer taskId) {
        return taskService.getTaskById(taskId);
    }

    @PutMapping
    public Result<QuadrantTask> updateTask(@RequestBody QuadrantTask task) {
        return taskService.updateTask(task);
    }

    @DeleteMapping("/{taskId}")
    public Result<Void> deleteTask(@PathVariable Integer taskId) {
        return taskService.deleteTask(taskId);
    }
}