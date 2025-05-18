package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.quadrant.QuadrantTaskDTO;
import com.springleaf.zhihui.model.entity.QuadrantTask;
import com.springleaf.zhihui.model.vo.quadrant.QuadrantTaskVO;
import com.springleaf.zhihui.service.QuadrantTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/quadrant-task")
public class QuadrantTaskController {

    @Autowired
    private QuadrantTaskService taskService;

    /**
     * 添加四象限任务
     */
    @PostMapping("/insert")
    public Result<Void> createTask(@RequestBody QuadrantTaskDTO quadrantTaskDTO) {
        return taskService.createTask(quadrantTaskDTO);
    }

    /**
     * 获取所有四象限任务
     */
    @GetMapping("/getAll")
    public Result<List<QuadrantTaskVO>> getAllQuadrantTask() {
        return taskService.getAllQuadrantTask();
    }

    /**
     * 更新任务为完成
     */
    @PutMapping("/completed")
    public Result<Void> updateToCompleted(@RequestParam Integer QuadrantTaskId) {
        return taskService.updateToCompleted(QuadrantTaskId);
    }

    /**
     * 获取用户象限任务数
     */
    @GetMapping("/count")
    public Result<Integer> countAllTask() {
        return taskService.countAllTask();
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