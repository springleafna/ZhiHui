package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.dailyTask.DailyTaskDTO;
import com.springleaf.zhihui.model.dto.dailyTask.DailyTaskUpdateDTO;
import com.springleaf.zhihui.model.vo.dailyTask.DailyTaskListVO;
import com.springleaf.zhihui.service.DailyTaskService;
import jakarta.annotation.Resource;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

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
    public Result<DailyTaskListVO> listDailyTaskByUserId(
            @RequestParam
            @DateTimeFormat(pattern = "yyyy-MM-dd")
            Date taskDate) {
        return dailyTaskService.listDailyTaskByUserId(taskDate);
    }

    /**
     * 将某条任务设置为完成/未完成状态
     */
    @PutMapping("/complete")
    public Result<Void> updateDailyTaskCompleted(@RequestParam Integer dailyTaskId, @RequestParam Integer completed) {
        return dailyTaskService.updateDailyTaskCompleted(dailyTaskId, completed);
    }

    /**
     * 删除某条任务
     */
    @DeleteMapping("/delete")
    public Result<Void> deleteDailyTaskById(@RequestParam Integer dailyTaskId) {
        return dailyTaskService.deleteDailyTaskById(dailyTaskId);
    }

    /**
     *  更新每日任务信息
     */
    @PutMapping("/update")
    public Result<Void> updateDailyTaskById(@RequestBody DailyTaskUpdateDTO dailyTaskUpdateDTO) {
        return dailyTaskService.updateDailyTaskById(dailyTaskUpdateDTO);
    }

    /**
     * 查询用户今日任务数量
     */
    @GetMapping("/count")
    public Result<Integer> countDailyTaskByUserId() {
        return dailyTaskService.countDailyTaskByUserId();
    }

}

