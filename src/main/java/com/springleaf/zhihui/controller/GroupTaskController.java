package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.dto.GroupTaskDTO;
import com.springleaf.zhihui.domain.entity.GroupTask;
import com.springleaf.zhihui.service.GroupTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/groupTask")
public class GroupTaskController {

    @Autowired
    private GroupTaskService groupTaskService;

    @PostMapping
    public Result<Void> insertGroupTask(@RequestBody GroupTaskDTO groupTaskDTO) {
        return groupTaskService.insertGroupTask(groupTaskDTO);
    }

    @DeleteMapping("/{groupId}")
    public Result<Void> deleteGroupTask(@PathVariable("groupId") Integer groupId) {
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
