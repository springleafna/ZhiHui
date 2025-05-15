package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.memo.MemoDTO;
import com.springleaf.zhihui.model.dto.memo.MemoUpdateDTO;
import com.springleaf.zhihui.model.entity.Memo;
import com.springleaf.zhihui.model.vo.memo.MemoVO;
import com.springleaf.zhihui.service.MemoService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/memo")
public class MemoController {
    @Resource
    private MemoService memoService;

    /**
     * 新增便签
     */
    @PostMapping("/insert")
    public Result<Void> insertMemo(@RequestBody MemoDTO memoDTO) {
        return memoService.insertMemo(memoDTO);
    }

    /**
     * 删除便签
     */
    @DeleteMapping("/delete")
    public Result<Void> deleteMemo(@RequestParam("memoId") Integer memoId) {
        return memoService.deleteMemo(memoId);
    }

    /**
     * 更新便签
     */
    @PutMapping
    public Result<Void> updateMemo(@RequestBody MemoUpdateDTO memoUpdateDTO) {
        return memoService.updateMemo(memoUpdateDTO);
    }

    /**
     * 获取用户的便签列表
     */
    @GetMapping("/list")
    public Result<List<MemoVO>> getMemoList() {
        return memoService.getMemoList();
    }

    /**
     * 获取用户便签数
     */
    @GetMapping("/count")
    public Result<Integer> countMemoByUserId() {
        return memoService.countMemoByUserId();
    }


    @GetMapping("/{memoId}")
    public Result<Memo> selectMemoById(@PathVariable("memoId") Integer memoId) {
        return memoService.selectMemoById(memoId);
    }

    @GetMapping("/{userId}")
    public Result<Memo> selectMemoByUserId(@PathVariable("userId") Integer userId) {
        return memoService.selectMemoByUserId(userId);
    }

    @GetMapping("/{keywords}")
    public Result<Memo> selectMemoByKeywords(@PathVariable("keywords") String keywords) {
        return memoService.selectMemoByKeywords(keywords);
    }
}
