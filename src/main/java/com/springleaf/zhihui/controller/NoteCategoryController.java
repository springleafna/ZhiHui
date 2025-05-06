
package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.entity.NoteCategory;
import com.springleaf.zhihui.service.NoteCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * @autor:CWJ
 * @time:2025/5/6
 **/


@RestController
@RequestMapping("/api/note-category")
public class NoteCategoryController {

    @Autowired
    private NoteCategoryService categoryService;

    @PostMapping
    public Result<NoteCategory> createCategory(@RequestBody NoteCategory category) {
        return categoryService.createCategory(category);
    }

    @GetMapping("/{categoryId}")
    public Result<NoteCategory> getCategoryById(@PathVariable Long categoryId) {
        return categoryService.getCategoryById(categoryId);
    }

    @GetMapping("/user/{userId}")
    public Result<List<NoteCategory>> getCategoriesByUser(@PathVariable Long userId) {
        return categoryService.getCategoriesByUser(userId);
    }

    @PutMapping
    public Result<NoteCategory> updateCategory(@RequestBody NoteCategory category) {
        return categoryService.updateCategory(category);
    }

    @DeleteMapping("/{categoryId}")
    public Result<Void> deleteCategory(@PathVariable Long categoryId) {
        return categoryService.deleteCategory(categoryId);
    }
}