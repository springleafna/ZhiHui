package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.dto.DailyTaskDTO;
import com.springleaf.zhihui.domain.dto.DailyTaskUpdateDTO;
import com.springleaf.zhihui.domain.entity.DailyTask;
import com.springleaf.zhihui.domain.vo.DailyTaskListVO;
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

    /**
     * 新增每日任务
     */
    @PostMapping("/save")
    public Result<Void> saveDailyTask(@RequestBody DailyTaskDTO dailyTaskDTO) {
        return dailyTaskService.saveDailyTask(dailyTaskDTO);
    }

    /**
     * 查看当前用户某天的每日任务列表
     */
    @GetMapping("/list")
    public Result<DailyTaskListVO> listDailyTaskByUserId(@RequestParam Integer userId, @RequestParam Date taskDate) {
        return dailyTaskService.listDailyTaskByUserId(userId, taskDate);
    }

    /**
     * 将某条任务设置为完成状态
     */
    @PutMapping("/complete")
    public Result<Void> updateDailyTaskCompleted(@RequestParam Integer dailyTaskId) {
        return dailyTaskService.updateDailyTaskCompleted(dailyTaskId);
    }

    /**
     * 删除某条任务
     */
    @DeleteMapping("/delete")
    public Result<Void> deleteDailyTaskById(@RequestParam Integer dailyTaskId) {
        return dailyTaskService.deleteDailyTaskById(dailyTaskId);
    }

    @PutMapping("/update")
    public Result<Void> updateDailyTaskById(@RequestBody DailyTaskUpdateDTO dailyTaskUpdateDTO) {
        return dailyTaskService.updateDailyTaskById(dailyTaskUpdateDTO);
    }
}

