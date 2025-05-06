package com.springleaf.zhihui.service.impl;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.mapper.NoteMapper;
import com.springleaf.zhihui.model.entity.Note;
import com.springleaf.zhihui.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteServiceImpl implements NoteService {

    @Autowired
    private NoteMapper noteMapper;

    @Override
    public Result<Void> insertNote(Note note) {
        noteMapper.insertNote(note);
        return Result.success();
    }

    @Override
    public Result<Void> deleteNote(Long noteId) {
        Note note = noteMapper.selectNoteByNoteId(noteId);
        if (note == null) {
            return Result.error("找不到该笔记");
        }
        noteMapper.deleteNote(noteId);
        return Result.success();
    }

    @Override
    public Result<Void> updateNote(Note note) {
        Note updateNote = noteMapper.selectNoteByNoteId(note.getNoteId());
        if (updateNote == null) {
            return Result.error("找不到该笔记");
        }
        noteMapper.updateNote(note);
        return Result.success();
    }

    @Override
    public Result<Note> selectNoteByNoteId(Long noteId) {
        Note note = noteMapper.selectNoteByNoteId(noteId);
        if (note == null) {
            return Result.error("找不到该笔记");
        }
        return Result.success(note);
    }

    @Override
    public Result<List<Note>> selectNoteListByUserId(Long userId) {
        List<Note> noteList = noteMapper.selectNoteListByUserId(userId);
        if (noteList == null || noteList.isEmpty()) {
            return Result.error("该用户没有笔记");
        }
        return Result.success(noteList);
    }

    @Override
    public Result<List<Note>> selectNoteListByUserIdAndNoteCategoryId(Long userId, Long noteCategoryId) {
        List<Note> noteList = noteMapper.selectNoteListByUserIdAndNoteCategoryId(userId, noteCategoryId);
        if (noteList == null || noteList.isEmpty()) {
            return Result.error("该用户没有笔记");
        }
        return Result.success(noteList);
    }
}
