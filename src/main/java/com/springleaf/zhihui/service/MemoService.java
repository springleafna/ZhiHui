package com.springleaf.zhihui.service;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.entity.Memo;

public interface MemoService {
    Result<Void> insertMemo(Memo memo);

    Result<Void> deleteMemo(Integer memoId);

    Result<Memo> updateMemo(Memo memo);

    Result<Memo> selectMemoById(Integer memoId);

    Result<Memo> selectMemoByUserId(Integer userId);

    Result<Memo> selectMemoByKeywords(String keywords);
}
