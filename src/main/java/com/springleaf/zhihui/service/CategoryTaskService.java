package com.springleaf.zhihui.service;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.entity.CategoryTask;

import java.util.List;

public interface CategoryTaskService {
    //新增任务类
    Result<Void> insertCategoryTask(CategoryTask categoryTask);

    //删除任务类
    Result<Void> deleteCategoryTask(Integer categoryId);

    //更新任务类
    Result<Void> updateCategoryTask(CategoryTask categoryTask);

    //查询任务类列表，通过groupId
    Result<List<CategoryTask>> selectListCategoryTask(Integer groupId);
}
