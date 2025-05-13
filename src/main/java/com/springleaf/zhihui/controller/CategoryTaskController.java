package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.longtermtask.CategoryTaskDTO;
import com.springleaf.zhihui.model.entity.CategoryTask;
import com.springleaf.zhihui.service.CategoryTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categoryTask")
public class CategoryTaskController {

    @Autowired
    private CategoryTaskService categoryTaskService;

    /**
     * 新增任务类
     */
    @PostMapping("/insert")
    public Result<Void> insertCategoryTask(@RequestBody CategoryTaskDTO categoryTaskDTO) {
        return categoryTaskService.insertCategoryTask(categoryTaskDTO);
    }

    /**
     * 删除任务类 同时删除该类下的所有长期任务
     */
    @DeleteMapping("/delete")
    public Result<Void> deleteCategoryTask(@RequestParam Integer categoryId) {
        return categoryTaskService.deleteCategoryTask(categoryId);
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
