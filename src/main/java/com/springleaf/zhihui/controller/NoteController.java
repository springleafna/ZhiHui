package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.entity.Note;
import com.springleaf.zhihui.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/note")
public class NoteController {

    @Autowired
    private NoteService noteService;

    @PostMapping("/insertNote")
    public Result<Void> insertNote(@RequestBody Note note) {
        return noteService.insertNote(note);
    }

    @DeleteMapping("/deleteNote/{noteId}")
    public Result<Void> deleteNote(@PathVariable("noteId") Long noteId) {
        return noteService.deleteNote(noteId);
    }

    @PutMapping("/updateNote")
    public Result<Void> updateNote(@RequestBody Note note) {
        return noteService.updateNote(note);
    }

    @GetMapping("selectNote/{noteId}")
    public Result<Note> selectNoteByNoteId(@PathVariable("noteId") Long noteId) {
        return noteService.selectNoteByNoteId(noteId);
    }

    @GetMapping("selectNoteListByUserId/{userId}")
    public Result<List<Note>> selectNoteListByUserId(@PathVariable("userId") Long userId) {
        return noteService.selectNoteListByUserId(userId);
    }

    @GetMapping("selectNoteListByUserIdAndNoteCategoryId/{userId}/{noteCategoryId}")
    public Result<List<Note>> selectNoteListByUserIdAndNoteCategoryId(@PathVariable("userId") Long userId, @PathVariable("noteCategoryId") Long noteCategoryId) {
        return noteService.selectNoteListByUserIdAndNoteCategoryId(userId, noteCategoryId);
    }
}
