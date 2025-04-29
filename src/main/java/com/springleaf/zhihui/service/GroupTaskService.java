package com.springleaf.zhihui.service;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.dto.GroupTaskDTO;
import com.springleaf.zhihui.domain.entity.GroupTask;
import com.springleaf.zhihui.domain.vo.GroupTaskVO;

import java.util.List;

public interface GroupTaskService {
    Result<Void> insertGroupTask(GroupTaskDTO groupTaskDTO);

    Result<Void> deleteGroupTask(Integer groupId);

    Result<Void> updateGroupTask(GroupTask groupTask);

    Result<GroupTask> selectGroupTaskByGroupId(Integer groupId);

    Result<GroupTask> selectGroupTaskByGroupName(String groupName);

    /**
     * 获取用户的所有任务组
     */
    Result<List<GroupTaskVO>> listGroupTask(Integer userId);
}
