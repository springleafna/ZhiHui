package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.longtermtask.LongTermTaskDTO;
import com.springleaf.zhihui.model.dto.longtermtask.LongTermTaskUpdateDTO;
import com.springleaf.zhihui.model.vo.longtermtask.CategoryTaskVO;
import com.springleaf.zhihui.model.vo.longtermtask.GroupTaskVO;
import com.springleaf.zhihui.model.vo.longtermtask.LongTermTaskListVO;
import com.springleaf.zhihui.service.LongTermTaskService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/longTermTask")
public class LongTermTaskController {

    @Resource
    private LongTermTaskService longTermTaskService;

    /**
     * 获取当前用户所有长期任务
     */
    @GetMapping("/listAll")
    public Result<List<GroupTaskVO>> listAllLongTermTask() {
        return longTermTaskService.listAllLongTermTask();
    }

    /**
     * 根据所属任务类Id查找所有长期任务列表
     */
    @GetMapping("/list")
    public Result<LongTermTaskListVO> listLongTermTask(@RequestParam Integer categoryId) {
        return longTermTaskService.listLongTermTask(categoryId);
    }

    /**
     * 新增长期任务
     */
    @PostMapping("/save")
    public Result<Void> saveLongTermTask(@RequestBody LongTermTaskDTO longTermTaskDTO) {
        return longTermTaskService.saveLongTermTask(longTermTaskDTO);
    }

    /**
     * 根据长期任务Id删除长期任务
     */
    @DeleteMapping("/delete")
    public Result<Void> deleteLongTermTaskById(@RequestParam Integer longTermTaskId) {
        return longTermTaskService.deleteLongTermTaskById(longTermTaskId);
    }

    /**
     * 修改长期任务信息
     */
    @PutMapping("/update")
    public Result<Void> updateLongTermTask(@RequestBody LongTermTaskUpdateDTO longTermTaskUpdateDTO) {
        return longTermTaskService.updateLongTermTask(longTermTaskUpdateDTO);
    }

    /**
     * 获取某个所属任务类下的所有未删除长期任务数
     */
    @GetMapping("/count")
    public Result<Integer> countLongTermTaskByUser(@RequestParam Integer categoryId) {
        return longTermTaskService.countLongTermTaskByUser(categoryId);
    }

    /**
     * 将某条长期任务设置为完成/未完成
     */
    @PutMapping("/complete")
    public Result<Void> updateLongTermTaskCompleted(@RequestParam Integer longTermTaskId, @RequestParam Integer completed) {
        return longTermTaskService.updateLongTermTaskCompleted(longTermTaskId, completed);
    }

    /**
     * 获取用户所有未完成长期任务数
     */
    @GetMapping("/countAll")
    public Result<Integer> countAllLongTermTask() {
        return longTermTaskService.countAllLongTermTask();
    }
}
