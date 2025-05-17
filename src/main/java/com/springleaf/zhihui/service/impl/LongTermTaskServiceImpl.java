package com.springleaf.zhihui.service.impl;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.mapper.CategoryTaskMapper;
import com.springleaf.zhihui.mapper.GroupTaskMapper;
import com.springleaf.zhihui.model.dto.longtermtask.LongTermTaskDTO;
import com.springleaf.zhihui.model.dto.longtermtask.LongTermTaskUpdateDTO;
import com.springleaf.zhihui.model.dto.task.LongTermTaskJsonDTO;
import com.springleaf.zhihui.model.entity.CategoryTask;
import com.springleaf.zhihui.model.entity.GroupTask;
import com.springleaf.zhihui.model.entity.LongTermTask;
import com.springleaf.zhihui.model.vo.longtermtask.CategoryTaskVO;
import com.springleaf.zhihui.model.vo.longtermtask.GroupTaskVO;
import com.springleaf.zhihui.model.vo.longtermtask.LongTermTaskListVO;
import com.springleaf.zhihui.model.vo.longtermtask.LongTermTaskVO;
import com.springleaf.zhihui.enums.TaskStatus;
import com.springleaf.zhihui.mapper.LongTermTaskMapper;
import com.springleaf.zhihui.service.LongTermTaskService;
import com.springleaf.zhihui.utils.ThreadLocalUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
public class LongTermTaskServiceImpl implements LongTermTaskService {

    @Resource
    private LongTermTaskMapper longTermTaskMapper;
    @Resource
    private GroupTaskMapper groupTaskMapper;
    @Resource
    private CategoryTaskMapper categoryTaskMapper;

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
                .map(this::convertToLongTermTaskVO)
                .forEach(longTermTaskCompletedVOList::add);

        longTermTaskList.stream()
                .filter(task -> task.getCompleted() == TaskStatus.NOT_COMPLETED.getCode())
                .map(this::convertToLongTermTaskVO)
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
        longTermTask.setUserId(ThreadLocalUtil.get());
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

    @Override
    public Result<List<GroupTaskVO>> listAllLongTermTask() {
        Long userId = ThreadLocalUtil.get();
        if (userId == null) {
            return Result.error("用户ID不能为空！");
        }

        // 1. 批量查询所有任务组、任务类、长期任务，避免N+1查询
        List<GroupTask> groupTasks = groupTaskMapper.listGroupTask(userId);
        if (CollectionUtils.isEmpty(groupTasks)) {
            return Result.success(Collections.emptyList());
        }

        // 提取所有任务组ID
        List<Integer> groupIds = groupTasks.stream()
                .map(GroupTask::getGroupId)
                .collect(Collectors.toList());

        // 批量查询所有任务类（按任务组分组）
        List<CategoryTask> categoryTasks = categoryTaskMapper.batchSelectByGroupIds(groupIds);
        Map<Integer, List<CategoryTask>> categoryTaskMap = categoryTasks.stream()
                .collect(Collectors.groupingBy(CategoryTask::getGroupId));

        // 提取所有任务类ID
        List<Integer> categoryIds = categoryTasks.stream()
                .map(CategoryTask::getCategoryId)
                .collect(Collectors.toList());

        // 批量查询所有长期任务（按任务类分组）
        List<LongTermTask> longTermTasks = longTermTaskMapper.batchSelectByCategoryIds(categoryIds);
        Map<Integer, List<LongTermTask>> longTermTaskMap = longTermTasks.stream()
                .collect(Collectors.groupingBy(LongTermTask::getCategoryId));

        // 2. 转换为VO对象
        List<GroupTaskVO> result = groupTasks.stream()
                .map(groupTask -> {
                    GroupTaskVO vo = convertToGroupVO(groupTask);
                    List<CategoryTask> categories = categoryTaskMap.getOrDefault(groupTask.getGroupId(), Collections.emptyList());
                    List<CategoryTaskVO> categoryVOs = categories.stream()
                            .map(category -> {
                                CategoryTaskVO categoryVO = convertToCategoryVO(category);
                                List<LongTermTask> tasks = longTermTaskMap.getOrDefault(category.getCategoryId(), Collections.emptyList());
                                categoryVO.setLongTermTaskDTOList(convertToTaskVOs(tasks));
                                return categoryVO;
                            })
                            .collect(Collectors.toList());
                    vo.setCategoryTaskVOList(categoryVOs);
                    return vo;
                })
                .collect(Collectors.toList());

        return Result.success(result);
    }

    @Override
    public Result<Void> updateLongTermTaskCompleted(Integer longTermTaskId, Integer completed) {
        if (longTermTaskId == null) {
            return Result.error("长期任务Id不能为空！");
        }
        longTermTaskMapper.updateLongTermTaskCompleted(longTermTaskId, completed);
        return Result.success();
    }

    @Override
    public Result<Integer> countAllLongTermTask() {
        Long userId = ThreadLocalUtil.get();
        if (userId == null) {
            return Result.error("用户ID不能为空！");
        }

        Integer count = longTermTaskMapper.countAllLongTermTask(userId);
        return Result.success(count);
    }

    @Override
    public void saveLongTermTaskByAI(List<LongTermTaskJsonDTO> longTermTask) {
        Long userId = ThreadLocalUtil.get();
        if (longTermTask == null) {
            return;
        }

        // 1. 查询该用户是否存在名称为AI的任务组，没有则创建
        GroupTask groupTask = groupTaskMapper.selectGroupTaskByGroupName("AI", userId);
        if (groupTask == null) {
            GroupTask g = new GroupTask();
            g.setUserId(userId);
            g.setGroupName("AI");
            int groupId = groupTaskMapper.insertGroupTask(g);

            // 在该任务组下创建任务类
            CategoryTask c = new CategoryTask();
            c.setGroupId();
            c.setCategoryName("AI");
            int categoryId = categoryTaskMapper.insertCategoryTask(c);

            // 在该任务类下创建长期任务
            List<LongTermTask> longTermTaskList = longTermTask.stream()
                    .map(dto -> converToCategory(dto, userId, categoryId))
                    .toList();
            log.info("AI创建任务，保存长期任务集合：{}", longTermTaskList);
            longTermTaskMapper.saveLongTermTaskList(longTermTaskList);
        } else {
            // 2.如果存在AI任务组，就查询该AI任务组下是否有名称为AI的任务类

        }

        // 3. 转换实体类，批量插入长期任务
    }

    private LongTermTask converToCategory(LongTermTaskJsonDTO dto, Long userId, int categoryId) {
        LongTermTask longTermTask = new LongTermTask();
        longTermTask.setCategoryId(categoryId);
        longTermTask.setTaskName(dto.getTaskName());
        longTermTask.setDescription(dto.getDescription());
        longTermTask.setDueDate(dto.getDueDate());
        longTermTask.setPriority(dto.getPriority());
        // TODO longTermTask.setUserId(userId);
        return longTermTask;

    }

    // 将LongTermTask集合转换为VO集合
    private List<LongTermTaskVO> convertToTaskVOs(List<LongTermTask> source) {
        List<LongTermTaskVO> target = new ArrayList<>(source.size());
        for (LongTermTask l : source) {
            LongTermTaskVO longTermTaskVO = convertToLongTermTaskVO(l);
            target.add(longTermTaskVO);
        }
        return target;
    }

    // 将CategoryTask转换为VO对象
    private CategoryTaskVO convertToCategoryVO(CategoryTask source) {
        CategoryTaskVO target = new CategoryTaskVO();
        target.setCategoryId(source.getCategoryId());
        target.setCategoryName(source.getCategoryName());
        target.setGroupId(source.getGroupId());

        return target;
    }

    // 将GroupTask转换为VO对象
    private GroupTaskVO convertToGroupVO(GroupTask source) {
        GroupTaskVO target = new GroupTaskVO();
        target.setGroupId(source.getGroupId());
        target.setGroupName(source.getGroupName());
        target.setUserId(source.getUserId());

        return target;
    }


    /**
     * 将LongTermTask对象转换为VO对象
     */
    private LongTermTaskVO convertToLongTermTaskVO(LongTermTask l) {
        LongTermTaskVO longTermTaskVO = new LongTermTaskVO();
        longTermTaskVO.setTaskName(l.getTaskName());
        longTermTaskVO.setLongTerTaskId(l.getLongTermTaskId());
        longTermTaskVO.setCategoryId(l.getCategoryId());
        longTermTaskVO.setCompleted(l.getCompleted());
        longTermTaskVO.setDescription(l.getDescription());
        longTermTaskVO.setPriority(l.getPriority());
        longTermTaskVO.setDueDate(l.getDueDate());

        return longTermTaskVO;
    }
}
