package com.springleaf.zhihui.service.impl;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.mapper.NoteCategoryMapper;
import com.springleaf.zhihui.mapper.NoteMapper;
import com.springleaf.zhihui.model.entity.Note;
import com.springleaf.zhihui.model.vo.NoteByCategoryVO;
import com.springleaf.zhihui.service.NoteService;
import com.springleaf.zhihui.utils.ThreadLocalUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
@Slf4j
public class NoteServiceImpl implements NoteService {

    @Resource
    private NoteMapper noteMapper;
    @Resource
    private NoteCategoryMapper noteCategoryMapper;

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
    public Result<List<NoteByCategoryVO>> selectNoteListByUserIdAndNoteCategoryId(Long noteCategoryId) {
        Long userId = ThreadLocalUtil.get();
        if (userId ==  null) {
            return Result.error("用户Id不能为空！");
        }
        List<Note> noteList = noteMapper.selectNoteListByUserIdAndNoteCategoryId(userId, noteCategoryId);
        if (CollectionUtils.isEmpty(noteList)) {
            return Result.success(Collections.emptyList());
        }
        List<NoteByCategoryVO> noteByCategoryVOList = new ArrayList<>();
        for (Note n : noteList) {
            NoteByCategoryVO noteByCategoryVO = new NoteByCategoryVO();
            noteByCategoryVO.setTitle(n.getTitle());
            noteByCategoryVO.setNoteId(n.getNoteId());
            noteByCategoryVO.setUpdateTime(n.getUpdateTime());
            noteByCategoryVO.setNoteCategoryId(noteCategoryId);
            noteByCategoryVO.setCategoryName(noteCategoryMapper.getNameById(noteCategoryId));

            noteByCategoryVOList.add(noteByCategoryVO);
        }
        return Result.success(noteByCategoryVOList);
    }

    @Override
    public Result<List<NoteByCategoryVO>> selectNoteListNoCategoryId() {
        Long userId = ThreadLocalUtil.get();
        if (userId ==  null) {
            return Result.error("用户Id不能为空！");
        }
        List<Note> noteList = noteMapper.selectNoteNoCategory(userId);
        if (CollectionUtils.isEmpty(noteList)) {
            return Result.success(Collections.emptyList());
        }
        List<NoteByCategoryVO> noteByCategoryVOList = new ArrayList<>();
        for (Note n : noteList) {
            NoteByCategoryVO noteByCategoryVO = new NoteByCategoryVO();
            noteByCategoryVO.setTitle(n.getTitle());
            noteByCategoryVO.setNoteId(n.getNoteId());
            noteByCategoryVO.setUpdateTime(n.getUpdateTime());
            noteByCategoryVO.setNoteCategoryId(null);
            noteByCategoryVO.setCategoryName("未分类");

            noteByCategoryVOList.add(noteByCategoryVO);
        }
        return Result.success(noteByCategoryVOList);
    }

    @Override
    public Result<List<NoteByCategoryVO>> selectNoteListAll() {
        Long userId = ThreadLocalUtil.get();
        if (userId ==  null) {
            return Result.error("用户Id不能为空！");
        }
        List<Note> noteList = noteMapper.selectNoteListByUserId(userId);
        log.info("笔记列表：{}", noteList);
        if (CollectionUtils.isEmpty(noteList)) {
            return Result.success(Collections.emptyList());
        }
        List<NoteByCategoryVO> noteByCategoryVOList = new ArrayList<>();
        for (Note n : noteList) {
            log.info("当前笔记：{}", n);
            NoteByCategoryVO noteByCategoryVO = new NoteByCategoryVO();
            noteByCategoryVO.setTitle(n.getTitle());
            noteByCategoryVO.setNoteId(n.getNoteId());
            noteByCategoryVO.setUpdateTime(n.getUpdateTime());
            if (n.getNoteCategoryId() == null) {
                noteByCategoryVO.setNoteCategoryId(null);
                noteByCategoryVO.setCategoryName("未分类");
            } else {
                noteByCategoryVO.setNoteCategoryId(n.getNoteCategoryId());
                noteByCategoryVO.setCategoryName(noteCategoryMapper.getNameById(n.getNoteCategoryId()));
            }

            noteByCategoryVOList.add(noteByCategoryVO);
        }
        return Result.success(noteByCategoryVOList);
    }
}
