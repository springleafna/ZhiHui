package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.entity.Memo;
import com.springleaf.zhihui.service.MemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/memo")
public class MemoController {
    @Autowired
    private MemoService memoService;

    @PostMapping("/insertMemo")
    public Result<Void> insertMemo(@RequestBody Memo memo) {
        return memoService.insertMemo(memo);
    }

    @DeleteMapping("/{memoId}")
    public Result<Void> deleteMemo(@PathVariable("memoId") Integer memoId) {
        return memoService.deleteMemo(memoId);
    }

    @PutMapping
    public Result<Memo> updateMemo(@RequestBody Memo memo) {
        return memoService.updateMemo(memo);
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
