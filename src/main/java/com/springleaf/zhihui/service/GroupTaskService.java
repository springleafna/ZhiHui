package com.springleaf.zhihui.service;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.entity.GroupTask;

public interface GroupTaskService {
    Result<Void> insertGroupTask(GroupTask groupTask);

    Result<Void> deleteGroupTask(Integer groupId);

    Result<Void> updateGroupTask(GroupTask groupTask);

    Result<GroupTask> selectGroupTaskByGroupId(Integer groupId);

    Result<GroupTask> selectGroupTaskByGroupName(String groupName);
}
