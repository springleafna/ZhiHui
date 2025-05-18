package com.springleaf.zhihui.service.impl;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.mapper.DailyTaskMapper;
import com.springleaf.zhihui.mapper.LongTermTaskMapper;
import com.springleaf.zhihui.model.dto.quadrant.QuadrantTaskDTO;
import com.springleaf.zhihui.model.entity.QuadrantTask;
import com.springleaf.zhihui.mapper.QuadrantTaskMapper;
import com.springleaf.zhihui.model.vo.quadrant.QuadrantTaskVO;
import com.springleaf.zhihui.service.QuadrantTaskService;
import com.springleaf.zhihui.utils.ThreadLocalUtil;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class QuadrantTaskServiceImpl implements QuadrantTaskService {

    @Resource
    private QuadrantTaskMapper quadrantTaskMapper;
    @Resource
    private DailyTaskMapper dailyTaskMapper;
    @Resource
    private LongTermTaskMapper longTermTaskMapper;

    @Override
    public Result<Void> createTask(QuadrantTaskDTO quadrantTaskDTO) {
        Long userId = ThreadLocalUtil.get();
        if (userId == null) {
            return Result.error("用户Id不能为空！");
        }
        if (quadrantTaskDTO.getTaskId() == null) {
            return Result.error("任务Id不能为空！");
        }
        if (quadrantTaskDTO.getTaskType() == null) {
            return Result.error("任务类型不能为空！");
        }
        if (quadrantTaskDTO.getTitle() == null || quadrantTaskDTO.getTitle().isEmpty()) {
            return Result.error("任务标题不能为空！");
        }

        QuadrantTask quadrantTask = new QuadrantTask();
        quadrantTask.setTaskId(quadrantTaskDTO.getTaskId());
        quadrantTask.setUserId(userId);
        quadrantTask.setTitle(quadrantTaskDTO.getTitle());
        quadrantTask.setTaskType(quadrantTaskDTO.getTaskType());
        quadrantTask.setDescription(quadrantTaskDTO.getDescription());
        quadrantTask.setDueDate(quadrantTaskDTO.getDueDate());
        quadrantTask.setQuadrantType(quadrantTaskDTO.getQuadrantType());

        int result = quadrantTaskMapper.insert(quadrantTask);
        if (result > 0) {
            return Result.success();
        }
        return Result.error("创建任务失败");
    }

    @Override
    public Result<QuadrantTask> getTaskById(Integer taskId) {
        QuadrantTask task = quadrantTaskMapper.selectById(taskId);
        if (task == null || task.getDeleted() == 1) {
            return Result.error("任务不存在或已被删除");
        }
        return Result.success(task);
    }

    @Override
    public Result<QuadrantTask> updateTask(QuadrantTask task) {
        QuadrantTask existingTask = quadrantTaskMapper.selectById(task.getQuadrantTaskId());
        if (existingTask == null || existingTask.getDeleted() == 1) {
            return Result.error("任务不存在或已被删除");
        }

        // 更新必要字段
        task.setUpdateTime(new Date());
        int result = quadrantTaskMapper.update(task);
        if (result > 0) {
            return Result.success(quadrantTaskMapper.selectById(task.getQuadrantTaskId()));
        }
        return Result.error("更新任务失败");
    }

    @Override
    public Result<Void> deleteTask(Integer taskId) {
        QuadrantTask task = quadrantTaskMapper.selectById(taskId);
        if (task == null || task.getDeleted() == 1) {
            return Result.error("任务不存在或已被删除");
        }

        int result = quadrantTaskMapper.deleteById(taskId);
        if (result > 0) {
            return Result.success();
        }
        return Result.error("删除任务失败");
    }

    @Override
    public Result<List<QuadrantTaskVO>> getAllQuadrantTask() {
        Long userId = ThreadLocalUtil.get();
        if (userId == null) {
            return Result.error("用户Id不能为空！");
        }
        List<QuadrantTask> quadrantTaskList = quadrantTaskMapper.selectTaskListByUserId(userId);
        List<QuadrantTaskVO> quadrantTaskVOList = quadrantTaskList.stream()
                .map(this::convertToQuadrantVO)
                .collect(Collectors.toList());

        return Result.success(quadrantTaskVOList);
    }

    @Transactional
    @Override
    public Result<Void> updateToCompleted(Integer quadrantTaskId) {
        if (quadrantTaskId == null) {
            return Result.error("任务四象限Id不能为空！");
        }
        QuadrantTask quadrantTask = quadrantTaskMapper.selectById(quadrantTaskId);
        if (quadrantTask == null) {
            return Result.error("该四象限任务不存在！");
        }
        // 将该四象限任务更新为已完成
        quadrantTaskMapper.updateToCompleted(quadrantTaskId);
        // 将该四象限认为对应的每日/长期任务更新为已完成
        if (quadrantTask.getTaskType() == 0) {
            dailyTaskMapper.updateDailyTaskCompleted(quadrantTask.getTaskId(), 1);
        } else if (quadrantTask.getTaskType() == 1) {
            longTermTaskMapper.updateLongTermTaskCompleted(quadrantTask.getTaskId(), 1);
        }
        return Result.success();
    }

    @Override
    public Result<Integer> countAllTask() {
        Long userId = ThreadLocalUtil.get();
        if (userId == null) {
            return Result.error("用户Id不能为空！");
        }
        int count = quadrantTaskMapper.countAllTask(userId);

        return Result.success(count);
    }

    private QuadrantTaskVO convertToQuadrantVO(QuadrantTask q) {
        QuadrantTaskVO quadrantTaskVO = new QuadrantTaskVO();
        quadrantTaskVO.setQuadrantTaskId(q.getQuadrantTaskId());
        quadrantTaskVO.setQuadrantType(q.getQuadrantType());
        quadrantTaskVO.setTaskType(q.getTaskType());
        quadrantTaskVO.setTaskId(q.getTaskId());
        quadrantTaskVO.setTitle(q.getTitle());
        quadrantTaskVO.setDescription(q.getDescription());
        quadrantTaskVO.setDueDate(q.getDueDate());

        return quadrantTaskVO;
    }
}