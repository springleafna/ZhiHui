package com.springleaf.zhihui.service;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.note.NoteCategoryDTO;
import com.springleaf.zhihui.model.dto.note.NoteCategoryUpdateDTO;
import com.springleaf.zhihui.model.entity.NoteCategory;
import com.springleaf.zhihui.model.vo.note.NoteCategoryAddVO;
import com.springleaf.zhihui.model.vo.note.NoteCategoryVO;

import java.util.List;

public interface NoteCategoryService {
    Result<Void> createCategory(NoteCategoryDTO categoryDTO);
    Result<NoteCategory> getCategoryById(Long categoryId);
    Result<List<NoteCategoryVO>> getCategoriesByUser();
    Result<Void> updateCategory(NoteCategoryUpdateDTO categoryUpdateDTO);
    Result<Void> deleteCategory(Long categoryId);
    Result<List<NoteCategoryAddVO>> getAllNoteCategory();
}