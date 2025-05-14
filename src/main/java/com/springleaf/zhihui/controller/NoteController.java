package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.entity.Note;
import com.springleaf.zhihui.model.vo.NoteByCategoryVO;
import com.springleaf.zhihui.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/note")
public class NoteController {

    @Autowired
    private NoteService noteService;

    /**
     * 获取某个分类下的所有笔记
     */
    @GetMapping("/listByCategory")
    public Result<List<NoteByCategoryVO>> getNoteByCategory(@RequestParam Long noteCategoryId) {
        return noteService.selectNoteListByUserIdAndNoteCategoryId(noteCategoryId);
    }

    /**
     * 获取未分类笔记
     */
    @GetMapping("/listNoCategory")
    public Result<List<NoteByCategoryVO>> getNoteNoCategory() {
        return noteService.selectNoteListNoCategoryId();
    }

    /**
     * 获取所有笔记列表
     */
    @GetMapping("/allNote")
    public Result<List<NoteByCategoryVO>> getNoteAll() {
        return noteService.selectNoteListAll();
    }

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

}
