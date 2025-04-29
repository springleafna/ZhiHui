package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.dto.DailyTaskDTO;
import com.springleaf.zhihui.domain.entity.DailyTask;
import com.springleaf.zhihui.service.DailyTaskService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/dailyTask")
public class DailyTaskController {

    @Resource
    private DailyTaskService dailyTaskService;

    @PostMapping("/save")
    public Result<Void> saveDailyTask(@RequestBody DailyTaskDTO dailyTaskDTO) {
        return dailyTaskService.saveDailyTask(dailyTaskDTO);
    }

    @GetMapping("/list")
    public Result<List<DailyTask>> listDailyTaskByUserId(@RequestParam Integer userId, @RequestParam Date taskDate) {
        return dailyTaskService.listDailyTaskByUserId(userId, taskDate);
    }

    @PutMapping("/complete")
    public Result<Void> updateDailyTaskCompleted(@RequestParam Integer dailyTaskId) {
        return dailyTaskService.updateDailyTaskCompleted(dailyTaskId);
    }

    @DeleteMapping("/delete")
    public Result<Void> deleteDailyTaskById(@RequestParam Integer dailyTaskId) {
        return dailyTaskService.deleteDailyTaskById(dailyTaskId);
    }

    @PutMapping("/update")
    public Result<Void> updateDailyTaskById(@RequestParam String title,
                                            @RequestParam Integer priority,
                                            @RequestParam Date startTime,
                                            @RequestParam Integer dailyTaskId) {
        return dailyTaskService.updateDailyTaskById(title, priority, startTime, dailyTaskId);
    }
}

