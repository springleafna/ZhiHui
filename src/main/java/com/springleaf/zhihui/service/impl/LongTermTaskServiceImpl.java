package com.springleaf.zhihui.service.impl;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.dto.LongTermTaskDTO;
import com.springleaf.zhihui.domain.dto.LongTermTaskUpdateDTO;
import com.springleaf.zhihui.domain.entity.LongTermTask;
import com.springleaf.zhihui.domain.vo.LongTermTaskListVO;
import com.springleaf.zhihui.domain.vo.LongTermTaskVO;
import com.springleaf.zhihui.enums.TaskStatus;
import com.springleaf.zhihui.mapper.LongTermTaskMapper;
import com.springleaf.zhihui.service.LongTermTaskService;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LongTermTaskServiceImpl implements LongTermTaskService {

    @Resource
    private LongTermTaskMapper longTermTaskMapper;

    @Override
    public Result<LongTermTaskListVO> listLongTermTask(Integer categoryId) {
        if (categoryId == null) {
            return Result.error("所属任务类Id不能为空！");
        }
        // 根据所属任务组Id获取长期任务列表
        List<LongTermTask> longTermTaskList = longTermTaskMapper.listLongTermTask(categoryId);

        List<LongTermTaskVO> longTermTaskCompletedVOList = new ArrayList<>();
        List<LongTermTaskVO> longTermTaskNotCompletedVOList = new ArrayList<>();

        // 根据是否完成分类成两种集合
        longTermTaskList.stream()
                .filter(task -> task.getCompleted() == TaskStatus.COMPLETED.getCode())
                .map(this::convertToVO)
                .forEach(longTermTaskCompletedVOList::add);

        longTermTaskList.stream()
                .filter(task -> task.getCompleted() == TaskStatus.NOT_COMPLETED.getCode())
                .map(this::convertToVO)
                .forEach(longTermTaskNotCompletedVOList::add);

        return Result.success(new LongTermTaskListVO(longTermTaskCompletedVOList, longTermTaskNotCompletedVOList));
    }

    @Override
    public Result<Void> saveLongTermTask(LongTermTaskDTO longTermTaskDTO) {
        if (longTermTaskDTO.getCategoryId() == null) {
            return Result.error("所属任务类Id不能为空！");
        }
        if (longTermTaskDTO.getTaskName() == null || longTermTaskDTO.getTaskName().isEmpty()) {
            return Result.error("任务名称不能为空！");
        }
        LongTermTask longTermTask = new LongTermTask();
        BeanUtils.copyProperties(longTermTaskDTO, longTermTask);
        longTermTaskMapper.saveLongTermTask(longTermTask);
        return Result.success();
    }

    @Override
    public Result<Void> deleteLongTermTaskById(Integer longTermTaskId) {
        if (longTermTaskId == null) {
            return Result.error("长期任务Id不能为空！");
        }
        LongTermTask longTermTask = longTermTaskMapper.getLongTermTaskById(longTermTaskId);
        if (longTermTask == null) {
            return Result.error("该长期任务不存在！");
        }
        longTermTaskMapper.deleteLongTermTaskById(longTermTaskId);
        return Result.success();
    }

    @Override
    public Result<Void> updateLongTermTask(LongTermTaskUpdateDTO longTermTaskUpdateDTO) {
        if (longTermTaskUpdateDTO.getLongTermTaskId() == null) {
            return Result.error("长期任务Id不能为空！");
        }
        LongTermTask longTermTask = new LongTermTask();
        BeanUtils.copyProperties(longTermTaskUpdateDTO, longTermTask);
        longTermTaskMapper.updateLongTermTask(longTermTask);
        return Result.success();
    }

    @Override
    public Result<Integer> countLongTermTaskByUser(Integer categoryId) {
        if (categoryId == null) {
            return Result.error("所属任务类Id不能为空！");
        }
        int count = longTermTaskMapper.countLongTermTaskByUser(categoryId);
        return Result.success(count);
    }

    @Override
    public Result<Void> setLongTermTaskCompleted(Integer longTermTaskId) {
        if (longTermTaskId == null) {
            return Result.error("长期任务Id不能为空！");
        }
        LongTermTask longTermTask = longTermTaskMapper.getLongTermTaskById(longTermTaskId);
        if (longTermTask == null) {
            return Result.error("该长期任务不存在！");
        }
        longTermTaskMapper.setLongTermTaskCompleted(longTermTaskId);
        return Result.success();
    }

    /**
     * 将实体类对象转换为VO对象
     */
    private LongTermTaskVO convertToVO(LongTermTask task) {
        LongTermTaskVO vo = new LongTermTaskVO();
        BeanUtils.copyProperties(task, vo);
        return vo;
    }
}
