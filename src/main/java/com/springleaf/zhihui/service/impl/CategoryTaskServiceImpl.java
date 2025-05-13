package com.springleaf.zhihui.service.impl;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.mapper.CategoryTaskMapper;
import com.springleaf.zhihui.mapper.LongTermTaskMapper;
import com.springleaf.zhihui.model.dto.longtermtask.CategoryTaskDTO;
import com.springleaf.zhihui.model.entity.CategoryTask;
import com.springleaf.zhihui.service.CategoryTaskService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoryTaskServiceImpl implements CategoryTaskService {

    @Resource
    private CategoryTaskMapper categoryTaskMapper;
    @Resource
    private LongTermTaskMapper longTermTaskMapper;

    @Override
    public Result<Void> insertCategoryTask(CategoryTaskDTO categoryTaskDTO) {
        Integer groupId = categoryTaskDTO.getGroupId();
        String categoryName = categoryTaskDTO.getCategoryName();
        if (groupId == null) {
            return Result.error("所属组ID不能为空！");
        }
        if (categoryName == null || categoryName.isEmpty()) {
            return Result.error("所属组ID不能为空！");
        }
        CategoryTask categoryTask = new CategoryTask();
        categoryTask.setCategoryName(categoryName);
        categoryTask.setGroupId(groupId);

        int i = categoryTaskMapper.insertCategoryTask(categoryTask);
        if (i > 0) {
            return Result.success();
        }
        return Result.error("新增任务类失败！");
    }

    /**
     * 使用声明式事务，防止删除出错未回滚
     */
    @Transactional
    @Override
    public Result<Void> deleteCategoryTask(Integer categoryId) {
        CategoryTask categoryTask = categoryTaskMapper.selectCategoryTaskByCategoryId(categoryId);
        if (categoryTask == null) {
            return Result.error("分类任务不存在");
        }
        // 软删除该任务类下的所有长期任务
        longTermTaskMapper.deleteTaskByCategoryId(categoryId);
        // 软删除该任务类
        categoryTaskMapper.deleteCategoryTask(categoryId);
        return Result.success();
    }

    @Override
    public Result<Void> updateCategoryTask(CategoryTask categoryTask) {
        CategoryTask updateCategoryTask = categoryTaskMapper.selectCategoryTaskByCategoryId(categoryTask.getCategoryId());
        if (updateCategoryTask == null) {
            return Result.error("分类任务不存在");
        }
        categoryTaskMapper.updateCategoryTask(categoryTask);
        return Result.success();
    }

    @Override
    public Result<List<CategoryTask>> selectListCategoryTask(Integer groupId) {
        List<CategoryTask> categoryTask = categoryTaskMapper.selectListCategoryTaskByGroupId(groupId);
        if (categoryTask == null) {
            return Result.error("分类任务不存在");
        }
        return Result.success(categoryTask);
    }
}
