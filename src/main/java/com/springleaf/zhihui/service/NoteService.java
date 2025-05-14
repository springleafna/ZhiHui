package com.springleaf.zhihui.service;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.NoteDTO;
import com.springleaf.zhihui.model.entity.Note;
import com.springleaf.zhihui.model.vo.note.NoteByCategoryVO;
import com.springleaf.zhihui.model.vo.note.NoteVO;

import java.util.List;

public interface NoteService {

    Result<Void> insertNote(NoteDTO noteDTO);

    Result<Void> deleteNote(Long noteId);

    Result<Void> updateNote(Note note);

    Result<NoteVO> selectNoteByNoteId(Long noteId);

    Result<List<Note>> selectNoteListByUserId(Long userId);

    Result<List<NoteByCategoryVO>> selectNoteListByUserIdAndNoteCategoryId(Long noteCategoryId);

    Result<List<NoteByCategoryVO>> selectNoteListNoCategoryId();

    Result<List<NoteByCategoryVO>> selectNoteListAll();
}
