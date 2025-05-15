package com.springleaf.zhihui.service;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.memo.MemoDTO;
import com.springleaf.zhihui.model.dto.memo.MemoUpdateDTO;
import com.springleaf.zhihui.model.entity.Memo;
import com.springleaf.zhihui.model.vo.memo.MemoVO;

import java.util.List;

public interface MemoService {
    Result<Void> insertMemo(MemoDTO memoDTO);

    Result<Void> deleteMemo(Integer memoId);

    Result<Void> updateMemo(MemoUpdateDTO memoUpdateDTO);

    Result<Memo> selectMemoById(Integer memoId);

    Result<Memo> selectMemoByUserId(Integer userId);

    Result<Memo> selectMemoByKeywords(String keywords);

    Result<List<MemoVO>> getMemoList();

    /**
     * 获取用户便签数
     */
    Result<Integer> countMemoByUserId();
}
