package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.entity.CategoryTask;
import com.springleaf.zhihui.service.CategoryTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categoryTask")
public class CategoryTaskController {

    @Autowired
    private CategoryTaskService categoryTaskService;

    @PostMapping("/insertCategoryTask")
    public Result<Void> insertCategoryTask(@RequestBody CategoryTask categoryTask) {
        return categoryTaskService.insertCategoryTask(categoryTask);
    }

    @DeleteMapping("/deleteCategoryTask/{categoryTaskId}")
    public Result<Void> deleteCategoryTask(@PathVariable("categoryTaskId") Integer categoryTaskId) {
        return categoryTaskService.deleteCategoryTask(categoryTaskId);
    }

    @PutMapping("/updateCategoryTask")
    public Result<Void> updateCategoryTask(@RequestBody CategoryTask categoryTask) {
        return categoryTaskService.updateCategoryTask(categoryTask);
    }

    @GetMapping("/selectListCategoryTask/{categoryTaskId}")
    public Result<List<CategoryTask>> selectListCategoryTask(@PathVariable("categoryTaskId") Integer categoryTaskId) {
        return categoryTaskService.selectListCategoryTask(categoryTaskId);
    }
}
