package com.springleaf.zhihui.service.impl;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.mapper.CategoryTaskMapper;
import com.springleaf.zhihui.mapper.GroupTaskMapper;
import com.springleaf.zhihui.mapper.LongTermTaskMapper;
import com.springleaf.zhihui.model.dto.longtermtask.GroupTaskDTO;
import com.springleaf.zhihui.model.entity.GroupTask;
import com.springleaf.zhihui.model.vo.longtermtask.GroupTaskVO;
import com.springleaf.zhihui.service.GroupTaskService;
import com.springleaf.zhihui.utils.ThreadLocalUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class GroupTaskServiceImpl implements GroupTaskService {

    @Resource
    private GroupTaskMapper groupTaskMapper;
    @Resource
    private CategoryTaskMapper categoryTaskMapper;
    @Resource
    private LongTermTaskMapper longTermTaskMapper;

    @Override
    public Result<Void> insertGroupTask(GroupTaskDTO groupTaskDTO) {
        Long userId = ThreadLocalUtil.get();
        String groupName = groupTaskDTO.getGroupName();
        if (userId == null) {
            return Result.error("用户Id不能为空！");
        }
        if (groupName == null) {
            return Result.error("添加任务组参数不能为空！");
        }
        log.info("执行任务组创建功能，userId：{} groupName：{}", userId, groupName);

        GroupTask groupTask = new GroupTask();
        groupTask.setGroupName(groupName);
        groupTask.setUserId(userId);
        int i = groupTaskMapper.insertGroupTask(groupTask);
        if (i > 0) {
            return Result.success();
        }
        return Result.error("任务组创建失败！");
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result<Void> deleteGroupTask(Integer groupId) throws Exception {
        // 1. 校验任务组是否存在
        GroupTask groupTask = groupTaskMapper.selectGroupTaskByGroupId(groupId);
        if (groupTask == null) {
            return Result.error("该任务组不存在");
        }

        try {
            // 2. 获取该组下的所有任务类ID（可能为空集合）
            List<Integer> categoryIdList = categoryTaskMapper.getCategoryIdList(groupId);

            // 3. 只有当存在任务类时才执行任务删除
            if (!CollectionUtils.isEmpty(categoryIdList)) {
                longTermTaskMapper.deleteTaskByCategoryIdList(categoryIdList);
            }

            // 4. 删除任务类（即使没有也要执行，可能有0个任务类的情况）
            categoryTaskMapper.deleteCategoryTaskByGroupIdList(groupId);

            // 5. 最后删除任务组（确保前面的操作都成功）
            groupTaskMapper.deleteGroupTaskByGroupId(groupId);

            return Result.success();
        } catch (Exception e) {
            log.error("删除任务组失败，groupId: {}", groupId, e);
            throw new Exception("删除任务组失败");
        }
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
    public Result<List<GroupTaskVO>> listGroupTask(Long userId) {
        if (userId == null) {
            return Result.error("用户Id不能为空！");
        }
        List<GroupTask> groupTaskList = groupTaskMapper.listGroupTask(userId);
        List<GroupTaskVO> groupTaskVOList = new ArrayList<>(groupTaskList.size());
        for(GroupTask g : groupTaskList) {
            GroupTaskVO groupTaskVO = new GroupTaskVO();
            groupTaskVO.setGroupName(g.getGroupName());
            groupTaskVO.setUserId(g.getUserId());
            groupTaskVOList.add(groupTaskVO);
        }
        return Result.success(groupTaskVOList);
    }
}
