package com.springleaf.zhihui.service.impl;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.entity.GroupTask;
import com.springleaf.zhihui.mapper.GroupTaskMapper;
import com.springleaf.zhihui.service.GroupTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GroupTaskServiceImpl implements GroupTaskService {

    @Autowired
    private GroupTaskMapper groupTaskMapper;

    @Override
    public Result<Void> insertGroupTask(GroupTask groupTask) {
        groupTaskMapper.insertGroupTask(groupTask);
        return Result.success();
    }

    @Override
    public Result<Void> deleteGroupTask(Integer groupId) {
        GroupTask groupTask = groupTaskMapper.selectGroupTaskByGroupId(groupId);
        if (groupTask == null) {
            return Result.error("该小组不存在");
        }
        groupTaskMapper.deleteGroupTaskByGroupId(groupId);
        return Result.success();
    }

    @Override
    public Result<Void> updateGroupTask(GroupTask groupTask) {
        GroupTask updateGroupTask = groupTaskMapper.selectGroupTaskByGroupId(groupTask.getGroupId());
        if (updateGroupTask == null) {
            return Result.error("该小组不存在");
        }
        groupTaskMapper.updateGroupTask(groupTask);
        return Result.success();
    }

    @Override
    public Result<GroupTask> selectGroupTaskByGroupId(Integer groupId) {
        GroupTask groupTask = groupTaskMapper.selectGroupTaskByGroupId(groupId);
        if (groupTask == null) {
            return Result.error("该小组不存在");
        }
        return Result.success(groupTask);
    }

    @Override
    public Result<GroupTask> selectGroupTaskByGroupName(String groupName) {
        GroupTask groupTask = groupTaskMapper.selectGroupTaskByGroupName(groupName);
        if (groupTask == null) {
            return Result.error("该小组不存在");
        }
        return Result.success(groupTask);
    }
}
