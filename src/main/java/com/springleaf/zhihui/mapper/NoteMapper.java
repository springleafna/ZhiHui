package com.springleaf.zhihui.mapper;

import com.springleaf.zhihui.model.entity.Note;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface NoteMapper {

    //新增笔记
    int insertNote(Note note);

    //删除笔记
    int deleteNote(@Param("noteId") Long noteId);

    //更新笔记
    int updateNote(Note note);

    //查询笔记，通过noteId
    Note selectNoteByNoteId(@Param("noteId") Long noteId);

    //查询笔记列表，通过userId
    List<Note> selectNoteListByUserId(@Param("userId") Long userId);

    //查询笔记列表，通过userId和noteCategoryId
    List<Note> selectNoteListByUserIdAndNoteCategoryId(@Param("userId") Long userId, @Param("noteCategoryId") Long noteCategoryId);

    /**
     * 获取没有分类的笔记列表
     */
    List<Note> selectNoteNoCategory(Long userId);

    /**
     * 获取当前类别下的笔记数量
     */
    Integer countNoteByCategoryId(Long noteCategoryId);

    void updateNoteNotCategory(List<Long> noteIdList);

    int updateNoteNotCategoryByUserIdAndCategoryId(Long userId, Long categoryId);

    int countNoteByUserId(Long userId);
}
