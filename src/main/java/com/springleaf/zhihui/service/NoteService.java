package com.springleaf.zhihui.service;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.entity.Note;
import com.springleaf.zhihui.model.vo.NoteByCategoryVO;

import java.util.List;

public interface NoteService {

    Result<Void> insertNote(Note note);

    Result<Void> deleteNote(Long noteId);

    Result<Void> updateNote(Note note);

    Result<Note> selectNoteByNoteId(Long noteId);

    Result<List<Note>> selectNoteListByUserId(Long userId);

    Result<List<NoteByCategoryVO>> selectNoteListByUserIdAndNoteCategoryId(Long noteCategoryId);

    Result<List<NoteByCategoryVO>> selectNoteListNoCategoryId();

    Result<List<NoteByCategoryVO>> selectNoteListAll();
}
