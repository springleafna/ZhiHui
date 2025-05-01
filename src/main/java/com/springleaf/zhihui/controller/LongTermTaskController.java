package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.dto.LongTermTaskDTO;
import com.springleaf.zhihui.domain.dto.LongTermTaskUpdateDTO;
import com.springleaf.zhihui.domain.vo.LongTermTaskListVO;
import com.springleaf.zhihui.service.LongTermTaskService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/longTermTask")
public class LongTermTaskController {

    @Resource
    private LongTermTaskService longTermTaskService;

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
    @DeleteMapping("/delete/{id}")
    public Result<Void> deleteLongTermTaskById(@PathVariable("id") Integer longTermTaskId) {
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
     * 根据长期任务Id将任务设置为已完成
     */
    @PostMapping("/complete/{id}")
    public Result<Void> setLongTermTaskCompleted(@PathVariable("id") Integer longTermTaskId) {
        return longTermTaskService.setLongTermTaskCompleted(longTermTaskId);
    }
}
