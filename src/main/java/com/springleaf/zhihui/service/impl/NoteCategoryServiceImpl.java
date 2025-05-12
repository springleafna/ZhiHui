package com.springleaf.zhihui.service.impl;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.entity.NoteCategory;
import com.springleaf.zhihui.mapper.NoteCategoryMapper;
import com.springleaf.zhihui.service.NoteCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


/**
 * @autor:CWJ
 * @time:2025/5/6
 **/



@Service
public class NoteCategoryServiceImpl implements NoteCategoryService {

    @Autowired
    private NoteCategoryMapper categoryMapper;

    @Override
    public Result<NoteCategory> createCategory(NoteCategory category) {
        // 检查分类名称是否重复
        NoteCategory existing = categoryMapper.selectByUserAndName(category.getUserId(), category.getCategoryName());
        if (existing != null) {
            return Result.error("该分类名称已存在");
        }

        // 设置默认时间和删除标记
        category.setCreateTime(LocalDateTime.now());
        category.setUpdateTime(LocalDateTime.now());
        category.setDeleted(0);

        int result = categoryMapper.insert(category);
        if (result > 0) {
            return Result.success(category);
        }
        return Result.error("创建分类失败");
    }

    @Override
    public Result<NoteCategory> getCategoryById(Long categoryId) {
        NoteCategory category = categoryMapper.selectById(categoryId);
        if (category == null || category.getDeleted() == 1) {
            return Result.error("分类不存在或已被删除");
        }
        return Result.success(category);
    }

    @Override
    public Result<List<NoteCategory>> getCategoriesByUser(Long userId) {
        List<NoteCategory> categories = categoryMapper.selectByUserId(userId);
        return Result.success(categories);
    }

    @Override
    public Result<NoteCategory> updateCategory(NoteCategory category) {
        NoteCategory existing = categoryMapper.selectById(category.getNoteCategoryId());
        if (existing == null || existing.getDeleted() == 1) {
            return Result.error("分类不存在或已被删除");
        }

        // 检查新名称是否与其他分类冲突
        if (!existing.getCategoryName().equals(category.getCategoryName())) {
            NoteCategory conflict = categoryMapper.selectByUserAndName(existing.getUserId(), category.getCategoryName());
            if (conflict != null) {
                return Result.error("该分类名称已存在");
            }
        }

        // 更新时间
        category.setUpdateTime(LocalDateTime.now());
        int result = categoryMapper.update(category);
        if (result > 0) {
            return Result.success(categoryMapper.selectById(category.getNoteCategoryId()));
        }
        return Result.error("更新分类失败");
    }

    @Override
    public Result<Void> deleteCategory(Long categoryId) {
        NoteCategory category = categoryMapper.selectById(categoryId);
        if (category == null || category.getDeleted() == 1) {
            return Result.error("分类不存在或已被删除");
        }

        int result = categoryMapper.deleteById(categoryId);
        if (result > 0) {
            return Result.success();
        }
        return Result.error("删除分类失败");
    }
}