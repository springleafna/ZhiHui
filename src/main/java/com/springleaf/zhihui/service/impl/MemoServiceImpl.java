package com.springleaf.zhihui.service.impl;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.memo.MemoDTO;
import com.springleaf.zhihui.model.dto.memo.MemoUpdateDTO;
import com.springleaf.zhihui.model.entity.Memo;
import com.springleaf.zhihui.mapper.MemoMapper;
import com.springleaf.zhihui.model.vo.memo.MemoVO;
import com.springleaf.zhihui.service.MemoService;
import com.springleaf.zhihui.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@Service
public class MemoServiceImpl implements MemoService {

    @Autowired
    private MemoMapper memoMapper;

    @Override
    public Result<Void> insertMemo(MemoDTO memoDTO) {
        Long userId = ThreadLocalUtil.get();
        if (userId == null) {
            return Result.error("用户Id不能为空！");
        }
        Memo memo = new Memo();
        memo.setUserId(userId);
        memo.setContent(memoDTO.getContent());
        memoMapper.insertMemo(memo);
        return Result.success();
    }

    @Override
    public Result<Void> deleteMemo(Integer memoId) {
        if (memoId == null) {
            return Result.error("便签Id不能为空！");
        }
        Memo memo = memoMapper.selectMemoById(memoId);
        if (memo != null) {
            memoMapper.deleteMemoById(memoId);
            return Result.success();
        } else {
            return Result.error("该便签不存在");
        }
    }

    @Override
    public Result<Void> updateMemo(MemoUpdateDTO memoUpdateDTO) {
        if (memoUpdateDTO.getMemoId() == null) {
            return Result.error("便签Id不能为空！");
        }
        Memo updatedMemo = memoMapper.selectMemoById(memoUpdateDTO.getMemoId());
        if (updatedMemo != null) {
            updatedMemo.setContent(memoUpdateDTO.getContent());
            updatedMemo.setUpdateTime(new Date());
            memoMapper.updateMemo(updatedMemo);
            return Result.success();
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

    @Override
    public Result<List<MemoVO>> getMemoList() {
        Long userId = ThreadLocalUtil.get();
        if (userId == null) {
            return Result.error("用户Id不能为空！");
        }
        List<MemoVO> memoVOList = new ArrayList<>();
        List<Memo> memoList = memoMapper.getMemoList(userId);
        if (CollectionUtils.isEmpty(memoList)) {
            return Result.success(Collections.emptyList());
        }
        for (Memo m : memoList) {
            MemoVO memoVO = new MemoVO();
            memoVO.setMemoId(m.getMemoId());
            memoVO.setContent(m.getContent());
            memoVO.setUpdateTime(m.getUpdateTime());
            memoVOList.add(memoVO);
        }
        return Result.success(memoVOList);
    }

    @Override
    public Result<Integer> countMemoByUserId() {
        Long userId = ThreadLocalUtil.get();
        if (userId == null) {
            return Result.error("用户Id不能为空！");
        }
        Integer count = memoMapper.countMemoByUserId(userId);
        return Result.success(count);
    }

}
