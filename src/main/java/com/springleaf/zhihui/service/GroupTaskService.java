package com.springleaf.zhihui.service;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.longtermtask.GroupTaskDTO;
import com.springleaf.zhihui.model.entity.GroupTask;
import com.springleaf.zhihui.model.vo.longtermtask.GroupTaskVO;

import java.util.List;

public interface GroupTaskService {
    Result<Void> insertGroupTask(GroupTaskDTO groupTaskDTO);

    Result<Void> deleteGroupTask(Integer groupId) throws Exception;

    Result<Void> updateGroupTask(GroupTask groupTask);

    Result<GroupTask> selectGroupTaskByGroupId(Integer groupId);

    Result<GroupTask> selectGroupTaskByGroupName(String groupName);

    /**
     * 获取用户的所有任务组
     */
    Result<List<GroupTaskVO>> listGroupTask(Long userId);
}
