package com.springleaf.zhihui.service.impl;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.entity.Memo;
import com.springleaf.zhihui.mapper.MemoMapper;
import com.springleaf.zhihui.service.MemoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MemoServiceImpl implements MemoService {

    @Autowired
    private MemoMapper memoMapper;

    @Override
    public Result<Void> insertMemo(Memo memo) {
        memoMapper.insertMemo(memo);
        return Result.success();
    }

    @Override
    public Result<Void> deleteMemo(Integer memoId) {
        Memo memo = memoMapper.selectMemoById(memoId);
        if (memo != null) {
            memoMapper.deleteMemoById(memoId);
            return Result.success();
        } else {
            return Result.error("该便签不存在");
        }
    }

    @Override
    public Result<Memo> updateMemo(Memo memo) {
        Memo updatedMemo = memoMapper.selectMemoById(memo.getMemoId());
        if (updatedMemo != null) {
            memoMapper.updateMemo(memo);
            return Result.success(memo);
        } else {
            return Result.error("该便签不存在");
        }
    }

    @Override
    public Result<Memo> selectMemoById(Integer memoId) {
        Memo memo = memoMapper.selectMemoById(memoId);
        if (memo != null) {
            return Result.success(memo);
        } else {
            return Result.error("该便签不存在");
        }
    }

    @Override
    public Result<Memo> selectMemoByUserId(Integer userId) {
        Memo memo = memoMapper.selectMemoByUserId(userId);
        if (memo != null) {
            return Result.success(memo);
        } else {
            return Result.error("该用户没有便签");
        }
    }

    @Override
    public Result<Memo> selectMemoByKeywords(String Keywords) {
        Memo memo = memoMapper.selectMemoByKeywords(Keywords);
        if (memo != null) {
            return Result.success(memo);
        } else {
            return Result.error("该便签不存在");
        }
    }
}
