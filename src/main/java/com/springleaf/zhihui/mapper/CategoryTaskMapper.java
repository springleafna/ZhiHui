package com.springleaf.zhihui.mapper;

import com.springleaf.zhihui.model.entity.CategoryTask;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CategoryTaskMapper {

    /**
     * 新增任务类
     */
    int insertCategoryTask(CategoryTask categoryTask);

    //删除任务类
    int deleteCategoryTask(@Param("categoryId") Integer categoryId);

    //更新任务类
    int updateCategoryTask(CategoryTask categoryTask);

    //查询任务类,通过categoryId
    CategoryTask selectCategoryTaskByCategoryId(@Param("categoryId") Integer categoryId);

    //查询任务类列表，通过groupId
    List<CategoryTask> selectListCategoryTaskByGroupId(@Param("groupId") Integer groupId);

    // 根据任务组id集合批量获取任务类集合
    List<CategoryTask> batchSelectByGroupIds(List<Integer> groupIds);

    /**
     * 获取该组下的所有任务类ID
     */
    List<Integer> getCategoryIdList(Integer groupId);

    /**
     * 软删除该groupId下的所有任务类
     */
    void deleteCategoryTaskByGroupIdList(Integer groupId);

    /**
     * 根据名称和用户Id查找任务类
     */
    CategoryTask selectByNameAndGroupId(@Param("categoryName") String categoryName, @Param("groupId") Integer groupId);
}
