package com.springleaf.zhihui.service.impl;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.dto.GroupTaskDTO;
import com.springleaf.zhihui.domain.entity.GroupTask;
import com.springleaf.zhihui.domain.vo.GroupTaskVO;
import com.springleaf.zhihui.mapper.GroupTaskMapper;
import com.springleaf.zhihui.service.GroupTaskService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class GroupTaskServiceImpl implements GroupTaskService {

    @Autowired
    private GroupTaskMapper groupTaskMapper;

    @Override
    public Result<Void> insertGroupTask(GroupTaskDTO groupTaskDTO) {
        if (groupTaskDTO == null) {
            return Result.error("添加任务组参数不能为空！");
        }
        GroupTask groupTask = new GroupTask();
        BeanUtils.copyProperties(groupTaskDTO, groupTaskDTO);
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

    @Override
    public Result<List<GroupTaskVO>> listGroupTask(Integer userId) {
        if (userId == null) {
            return Result.error("用户Id不能为空！");
        }
        List<GroupTask> groupTaskList = groupTaskMapper.listGroupTask(userId);
        List<GroupTaskVO> groupTaskVOList = new ArrayList<>(groupTaskList.size());
        for(GroupTask g : groupTaskList) {
            GroupTaskVO groupTaskVO = new GroupTaskVO();
            groupTaskVO.setGroupName(g.getGroupName());
            groupTaskVO.setUserId(g.getUserId());
            groupTaskVO.setSortOrder(g.getSortOrder());
            groupTaskVOList.add(groupTaskVO);
        }
        return Result.success(groupTaskVOList);
    }
}
