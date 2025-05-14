package com.springleaf.zhihui.mapper;

import com.springleaf.zhihui.model.entity.NoteCategory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface NoteCategoryMapper {
    // 插入分类
    int insert(NoteCategory category);

    // 根据ID查询分类
    NoteCategory selectById(@Param("categoryId") Long categoryId);

    // 根据用户ID查询分类列表
    List<NoteCategory> selectByUserId(@Param("userId") Long userId);

    // 更新分类
    int update(NoteCategory category);

    // 软删除分类
    int deleteById(@Param("categoryId") Long categoryId);

    // 根据用户ID和分类名称查询分类（用于唯一性校验）
    NoteCategory selectByUserAndName(@Param("userId") Long userId, @Param("categoryName") String categoryName);

    /**
     * 根据id获取名称
     */
    String getNameById(Long noteCategoryId);
}