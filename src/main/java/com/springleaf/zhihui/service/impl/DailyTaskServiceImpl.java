package com.springleaf.zhihui.service.impl;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.dailyTask.DailyTaskDTO;
import com.springleaf.zhihui.model.dto.dailyTask.DailyTaskUpdateDTO;
import com.springleaf.zhihui.model.dto.task.DailyTaskJsonDTO;
import com.springleaf.zhihui.model.entity.DailyTask;
import com.springleaf.zhihui.model.vo.dailyTask.DailyTaskListVO;
import com.springleaf.zhihui.model.vo.dailyTask.DailyTaskVO;
import com.springleaf.zhihui.mapper.DailyTaskMapper;
import com.springleaf.zhihui.service.DailyTaskService;
import com.springleaf.zhihui.utils.ThreadLocalUtil;
import jakarta.annotation.Resource;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class DailyTaskServiceImpl implements DailyTaskService {
    @Resource
    private DailyTaskMapper dailyTaskMapper;

    @Override
    public Result<Void> saveDailyTask(DailyTaskDTO dailyTaskDTO) {
        DailyTask dailyTask = new DailyTask();
        Long userId = ThreadLocalUtil.get();
        if (userId == null) {
            Result.error("用户Id不能为空！");
        }
        BeanUtils.copyProperties(dailyTaskDTO, dailyTask);
        dailyTask.setUserId(userId);
        int insert = dailyTaskMapper.saveDailyTask(dailyTask);
        if (insert > 0) {
            return Result.success();
        }
        return Result.error("新增每日任务失败！");
    }

    @Override
    public Result<DailyTaskListVO> listDailyTaskByUserId(Date taskDate) {
        Long userId = ThreadLocalUtil.get();
        // 检查 userId 和 taskDate 是否都为空
        log.info("获取每日任务列表: userId = {} taskDate = {}", userId, taskDate);
        if (userId == null || taskDate == null) {
            return Result.error("用户Id和任务日期不能为空！");
        }

        try {
            // 获取用户某天完成的每日任务列表
            List<DailyTask> dailyTaskCompleted = dailyTaskMapper.listDailyTaskCompleted(userId, taskDate);
            // 获取用户某天未完成的每日任务列表
            List<DailyTask> dailyTaskNotCompleted = dailyTaskMapper.listDailyTaskNotCompleted(userId, taskDate);

            // 转换为VO对象
            List<DailyTaskVO> dailyTaskCompletedVOList = dailyTaskCompleted.stream()
                    .map(d -> {
                        DailyTaskVO dailyTaskVO = new DailyTaskVO();
                        BeanUtils.copyProperties(d, dailyTaskVO);
                        return dailyTaskVO;
                    })
                    .collect(Collectors.toList());

            List<DailyTaskVO> dailyTaskNotCompletedVOList = dailyTaskNotCompleted.stream()
                    .map(d -> {
                        DailyTaskVO dailyTaskVO = new DailyTaskVO();
                        BeanUtils.copyProperties(d, dailyTaskVO);
                        return dailyTaskVO;
                    })
                    .collect(Collectors.toList());

            // 组装
            DailyTaskListVO dailyTaskListVOList = new DailyTaskListVO(dailyTaskCompletedVOList, dailyTaskNotCompletedVOList);

            return Result.success(dailyTaskListVOList);
        } catch (Exception e) {
            // 增加错误处理机制，记录异常并返回错误信息
            return Result.error("查询每日任务失败: " + e.getMessage());
        }
    }

    @Override
    public Result<Void> updateDailyTaskCompleted(Integer dailyTaskId, Integer completed) {
        if (dailyTaskId == null) {
            return Result.error("每日任务Id不能为空！");
        }
        dailyTaskMapper.updateDailyTaskCompleted(dailyTaskId, completed);
        return Result.success();
    }

    @Override
    public Result<Void> deleteDailyTaskById(Integer dailyTaskId) {
        if (dailyTaskId == null) {
            return Result.error("每日任务Id不能为空！");
        }
        DailyTask dailyTask = dailyTaskMapper.getDailyTaskById(dailyTaskId);
        if (dailyTask == null) {
            return Result.error("该条任务不存在！");
        }
        dailyTaskMapper.deleteDailyTaskById(dailyTaskId);
        return Result.success();
    }

    @Override
    public Result<Void> updateDailyTaskById(DailyTaskUpdateDTO dailyTaskUpdateDTO) {
        // 检查 dailyTaskId 是否为空
        Integer dailyTaskId = dailyTaskUpdateDTO.getDailyTaskId();
        if (dailyTaskId == null) {
            return Result.error("每日任务Id不能为空！");
        }

        try {
            // 获取每日任务实体
            DailyTask dailyTask = dailyTaskMapper.getDailyTaskById(dailyTaskId);
            if (dailyTask == null) {
                return Result.error("每日任务不存在！");
            }

            // 直接将DTO的属性复制到原实体上，减少创建新的DailyTask对象
            BeanUtils.copyProperties(dailyTaskUpdateDTO, dailyTask);
            dailyTaskMapper.updateDailyTaskById(dailyTask);
            return Result.success();
        } catch (Exception e) {
            return Result.error("更新每日任务失败: " + e.getMessage());
        }
    }

    @Override
    public Result<Integer> countDailyTaskByUserId() {
        Long userId = ThreadLocalUtil.get();
        if (userId == null) {
            return Result.error("用户Id不能为空！");
        }

        // 获取今日时间
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String todayStr = sdf.format(new Date());
        Date today;
        try {
            today = sdf.parse(todayStr);
        } catch (ParseException e) {
            throw new RuntimeException("日期解析失败", e);
        }

        Integer count = dailyTaskMapper.countDailyTask(userId, today);
        return Result.success(count);
    }

    @Override
    public void saveDailyTaskByAI(List<DailyTaskJsonDTO> dailyTask) {
        Long userId = ThreadLocalUtil.get();
        if (dailyTask == null) {
            return;
        }

        // 获取今日时间
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String todayStr = sdf.format(new Date());
        Date today;
        try {
            today = sdf.parse(todayStr);
        } catch (ParseException e) {
            throw new RuntimeException("日期解析失败", e);
        }

        List<DailyTask> dailyTaskList = dailyTask.stream()
                .map(dto -> converToDailyTask(dto, userId, today))
                .toList();
        log.info("AI创建任务，保存每日任务集合：{}", dailyTaskList);

        dailyTaskMapper.saveDailyTaskList(dailyTaskList);
    }

    private DailyTask converToDailyTask(DailyTaskJsonDTO dto, Long userId, Date today) {
        DailyTask dailyTask = new DailyTask();
        dailyTask.setTitle(dto.getTitle());
        dailyTask.setDescription(dto.getDescription());
        dailyTask.setStartTime(dto.getStartTime());
        dailyTask.setEndTime(dailyTask.getEndTime());
        dailyTask.setPriority(dto.getPriority());
        dailyTask.setUserId(userId);
        dailyTask.setTaskDate(today);
        return dailyTask;
    }


}
