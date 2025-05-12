package com.springleaf.zhihui.service;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.entity.NoteCategory;

import java.util.List;

public interface NoteCategoryService {
    Result<NoteCategory> createCategory(NoteCategory category);
    Result<NoteCategory> getCategoryById(Long categoryId);
    Result<List<NoteCategory>> getCategoriesByUser(Long userId);
    Result<NoteCategory> updateCategory(NoteCategory category);
    Result<Void> deleteCategory(Long categoryId);
}