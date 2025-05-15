
package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.note.NoteCategoryDTO;
import com.springleaf.zhihui.model.dto.note.NoteCategoryUpdateDTO;
import com.springleaf.zhihui.model.entity.NoteCategory;
import com.springleaf.zhihui.model.vo.note.NoteCategoryAddVO;
import com.springleaf.zhihui.model.vo.note.NoteCategoryVO;
import com.springleaf.zhihui.service.NoteCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/note-category")
public class NoteCategoryController {

    @Autowired
    private NoteCategoryService categoryService;

    /**
     * 新增文章分类
     */
    @PostMapping("/insert")
    public Result<Void> createCategory(@RequestBody NoteCategoryDTO categoryDTO) {
        return categoryService.createCategory(categoryDTO);
    }

    /**
     * 获取所有文章分类
     */
    @GetMapping("/list")
    public Result<List<NoteCategoryVO>> getCategoriesByUser() {
        return categoryService.getCategoriesByUser();
    }

    /**
     * 更新笔记分类名称
     */
    @PutMapping("/update")
    public Result<Void> updateCategory(@RequestBody NoteCategoryUpdateDTO categoryUpdateDTO) {
        return categoryService.updateCategory(categoryUpdateDTO);
    }

    /**
     * 新增笔记时获取所有笔记类
     */
    @GetMapping("/allCategory")
    public Result<List<NoteCategoryAddVO>> getAllCategory() {
        return categoryService.getAllNoteCategory();
    }

    /**
     * 删除笔记分类
     */
    @DeleteMapping("/delete")
    public Result<Void> deleteCategory(@RequestParam Long categoryId) {
        return categoryService.deleteCategory(categoryId);
    }

    @GetMapping("/{categoryId}")
    public Result<NoteCategory> getCategoryById(@PathVariable Long categoryId) {
        return categoryService.getCategoryById(categoryId);
    }

}