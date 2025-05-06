package com.springleaf.zhihui.service.impl;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.entity.CategoryTask;
import com.springleaf.zhihui.mapper.CategoryTaskMapper;
import com.springleaf.zhihui.service.CategoryTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryTaskServiceImpl implements CategoryTaskService {

    @Autowired
    private CategoryTaskMapper categoryTaskMapper;

    @Override
    public Result<Void> insertCategoryTask(CategoryTask categoryTask) {
        categoryTaskMapper.insertCategoryTask(categoryTask);
        return Result.success();
    }

    @Override
    public Result<Void> deleteCategoryTask(Integer categoryId) {
        CategoryTask categoryTask = categoryTaskMapper.selectCategoryTaskByCategoryId(categoryId);
        if (categoryTask == null) {
            return Result.error("分类任务不存在");
        }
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
