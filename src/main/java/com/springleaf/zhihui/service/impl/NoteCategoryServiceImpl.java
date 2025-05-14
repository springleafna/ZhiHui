package com.springleaf.zhihui.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.mapper.NoteMapper;
import com.springleaf.zhihui.model.dto.NoteCategoryDTO;
import com.springleaf.zhihui.model.dto.NoteCategoryUpdateDTO;
import com.springleaf.zhihui.model.entity.Note;
import com.springleaf.zhihui.model.entity.NoteCategory;
import com.springleaf.zhihui.mapper.NoteCategoryMapper;
import com.springleaf.zhihui.model.vo.NoteCategoryVO;
import com.springleaf.zhihui.service.NoteCategoryService;
import com.springleaf.zhihui.utils.ThreadLocalUtil;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


@Service
public class NoteCategoryServiceImpl implements NoteCategoryService {

    @Resource
    private NoteCategoryMapper categoryMapper;
    @Resource
    private NoteMapper noteMapper;

    @Override
    public Result<Void> createCategory(NoteCategoryDTO categoryDTO) {
        Long userId = ThreadLocalUtil.get();
        if (userId == null) {
            return Result.error("用户Id不能为空！");
        }

        NoteCategory noteCategory = new NoteCategory();

        noteCategory.setCategoryName(categoryDTO.getCategoryName());
        noteCategory.setUserId(userId);

        int result = categoryMapper.insert(noteCategory);
        if (result > 0) {
            return Result.success();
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
    public Result<List<NoteCategoryVO>> getCategoriesByUser() {
        Long userId = ThreadLocalUtil.get();
        if (userId == null) {
            return Result.error("用户Id不能为空！");
        }
        List<NoteCategory> categories = categoryMapper.selectByUserId(userId);
        if (CollectionUtil.isEmpty(categories)) {
            return Result.success(Collections.emptyList());
        }
        List<NoteCategoryVO> categoryVOList = new ArrayList<>();
        for (NoteCategory n : categories) {
            NoteCategoryVO noteCategoryVO = new NoteCategoryVO();
            noteCategoryVO.setNoteCategoryId(n.getNoteCategoryId());
            noteCategoryVO.setCategoryName(n.getCategoryName());
            noteCategoryVO.setNoteNum(noteMapper.countNoteByCategoryId(n.getNoteCategoryId()));

            categoryVOList.add(noteCategoryVO);
        }
        return Result.success(categoryVOList);
    }

    @Override
    public Result<Void> updateCategory(NoteCategoryUpdateDTO categoryUpdateDTO) {
        NoteCategory existing = categoryMapper.selectById(categoryUpdateDTO.getNoteCategoryId());
        if (existing == null || existing.getDeleted() == 1) {
            return Result.error("分类不存在或已被删除");
        }
        if (categoryUpdateDTO.getCategoryName() == null || categoryUpdateDTO.getCategoryName().isEmpty()) {
            return Result.error("分类名称不能为空！");
        }

        NoteCategory noteCategory = new NoteCategory();
        noteCategory.setNoteCategoryId(categoryUpdateDTO.getNoteCategoryId());
        noteCategory.setCategoryName(categoryUpdateDTO.getCategoryName());
        int result = categoryMapper.update(noteCategory);
        if (result > 0) {
            return Result.success();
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