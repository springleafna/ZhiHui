package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.longtermtask.GroupTaskDTO;
import com.springleaf.zhihui.model.entity.GroupTask;
import com.springleaf.zhihui.service.GroupTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/groupTask")
public class GroupTaskController {

    @Autowired
    private GroupTaskService groupTaskService;

    /**
     * 任务组创建
     */
    @PostMapping("/insert")
    public Result<Void> insertGroupTask(@RequestBody GroupTaskDTO groupTaskDTO) {
        return groupTaskService.insertGroupTask(groupTaskDTO);
    }

    /**
     * 任务组删除
     */
    @DeleteMapping("/delete")
    public Result<Void> deleteGroupTask(@RequestParam Integer groupId) throws Exception {
        return groupTaskService.deleteGroupTask(groupId);
    }

    @PutMapping("/{groupId}")
    public Result<Void> updateGroupTask(@RequestBody GroupTask groupTask) {
        return groupTaskService.updateGroupTask(groupTask);
    }

    @GetMapping("/{groupId}")
    public Result<GroupTask> selectGroupTaskByGroupId(@PathVariable("groupId") Integer groupId) {
        return groupTaskService.selectGroupTaskByGroupId(groupId);
    }

    @GetMapping("/{groupName}")
    public Result<GroupTask> selectGroupTaskByGroupName(@PathVariable("groupName") String groupName) {
        return groupTaskService.selectGroupTaskByGroupName(groupName);
    }
}
