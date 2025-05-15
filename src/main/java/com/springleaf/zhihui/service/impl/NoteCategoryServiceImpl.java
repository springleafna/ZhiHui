package com.springleaf.zhihui.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.mapper.NoteMapper;
import com.springleaf.zhihui.model.dto.note.NoteCategoryDTO;
import com.springleaf.zhihui.model.dto.note.NoteCategoryUpdateDTO;
import com.springleaf.zhihui.model.entity.NoteCategory;
import com.springleaf.zhihui.mapper.NoteCategoryMapper;
import com.springleaf.zhihui.model.vo.note.NoteCategoryAddVO;
import com.springleaf.zhihui.model.vo.note.NoteCategoryVO;
import com.springleaf.zhihui.service.NoteCategoryService;
import com.springleaf.zhihui.utils.ThreadLocalUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;


@Slf4j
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

    @Transactional
    @Override
    public Result<Void> deleteCategory(Long categoryId) {
        Long userId = ThreadLocalUtil.get();
        if (userId == null) {
            return Result.error("用户Id不能为空！");
        }

        try {
            NoteCategory category = categoryMapper.selectById(categoryId);
            if (category == null || category.getDeleted() == 1) {
                return Result.error("分类不存在或已被删除");
            }

            // 更新该笔记分类下的所有笔记的分类为null
            int noteCount = noteMapper.updateNoteNotCategoryByUserIdAndCategoryId(userId, categoryId);
            log.info("更新了 {} 条笔记的分类为null", noteCount);

            // 删除该分类
            categoryMapper.deleteById(categoryId);

            return Result.success();
        } catch (Exception e) {
            log.error("删除笔记分类时发生异常: {}", e.getMessage());
            return Result.error("删除笔记分类失败");
        }
    }


    @Override
    public Result<List<NoteCategoryAddVO>> getAllNoteCategory() {
        Long userId = ThreadLocalUtil.get();
        if (userId == null) {
            return Result.error("用户Id不能为空！");
        }

        List<NoteCategory> categories = categoryMapper.selectByUserId(userId);
        log.info("执行获取用户id：{} 的所有笔记分类：{}", userId, categories);
        if (CollectionUtil.isEmpty(categories)) {
            return Result.success(Collections.emptyList());
        }

        List<NoteCategoryAddVO> categoryAddVOList = categories.stream()
                .map(n -> {
                    NoteCategoryAddVO vo = new NoteCategoryAddVO();
                    vo.setNoteCategoryId(n.getNoteCategoryId());
                    vo.setCategoryName(n.getCategoryName());
                    return vo;
                })
                .collect(Collectors.toList());

        return Result.success(categoryAddVOList);
    }

}