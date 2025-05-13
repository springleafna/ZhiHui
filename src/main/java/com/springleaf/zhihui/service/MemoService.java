package com.springleaf.zhihui.service;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.MemoDTO;
import com.springleaf.zhihui.model.dto.MemoUpdateDTO;
import com.springleaf.zhihui.model.entity.Memo;
import com.springleaf.zhihui.model.vo.MemoVO;

import java.util.List;

public interface MemoService {
    Result<Void> insertMemo(MemoDTO memoDTO);

    Result<Void> deleteMemo(Integer memoId);

    Result<Void> updateMemo(MemoUpdateDTO memoUpdateDTO);

    Result<Memo> selectMemoById(Integer memoId);

    Result<Memo> selectMemoByUserId(Integer userId);

    Result<Memo> selectMemoByKeywords(String keywords);

    Result<List<MemoVO>> getMemoList();
}
