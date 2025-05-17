package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.note.NoteDTO;
import com.springleaf.zhihui.model.dto.note.NoteUpdateDTO;
import com.springleaf.zhihui.model.entity.Note;
import com.springleaf.zhihui.model.vo.note.NoteByCategoryVO;
import com.springleaf.zhihui.model.vo.note.NoteVO;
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

    /**
     * 添加笔记
     */
    @PostMapping("/insertNote")
    public Result<Void> insertNote(@RequestBody NoteDTO noteDTO) {
        return noteService.insertNote(noteDTO);
    }

    /**
     * 删除笔记
     */
    @DeleteMapping("/deleteNote")
    public Result<Void> deleteNote(@RequestParam Long noteId) {
        return noteService.deleteNote(noteId);
    }

    /**
     * 更新笔记
     */
    @PutMapping("/updateNote")
    public Result<Void> updateNote(@RequestBody NoteUpdateDTO noteUpdateDTO) {
        return noteService.updateNote(noteUpdateDTO);
    }

    /**
     * 获取用户笔记数
     */
    @GetMapping("/count")
    public Result<Integer> getNoteCount() {
        return noteService.countNote();
    }

    @GetMapping("/selectNote")
    public Result<NoteVO> selectNoteByNoteId(@RequestParam Long noteId) {
        return noteService.selectNoteByNoteId(noteId);
    }

    @GetMapping("selectNoteListByUserId/{userId}")
    public Result<List<Note>> selectNoteListByUserId(@PathVariable("userId") Long userId) {
        return noteService.selectNoteListByUserId(userId);
    }

}
