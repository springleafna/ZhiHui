package com.springleaf.zhihui.mapper;

import com.springleaf.zhihui.domain.entity.CategoryTask;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface CategoryTaskMapper {

    //新增任务类
    int insertCategoryTask(CategoryTask categoryTask);

    //删除任务类
    int deleteCategoryTask(@Param("categoryId") Integer categoryId);

    //更新任务类
    int updateCategoryTask(CategoryTask categoryTask);

    //查询任务类,通过categoryId
    CategoryTask selectCategoryTaskByCategoryId(@Param("categoryId") Integer categoryId);

    //查询任务类,通过categoryName
    CategoryTask selectCategoryTaskByCategoryName(@Param("categoryName") String categoryName);
}
