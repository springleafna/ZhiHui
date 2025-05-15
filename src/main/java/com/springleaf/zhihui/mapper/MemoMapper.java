package com.springleaf.zhihui.mapper;

import com.springleaf.zhihui.model.entity.Memo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MemoMapper {
    int insertMemo(Memo memo);

    int deleteMemoById(@Param("memoId") int memoId);

    int updateMemo(Memo memo);

    Memo selectMemoById(@Param("memoId") int memoId);

    Memo selectMemoByUserId(@Param("userId") int userId);

    Memo selectMemoByKeywords(@Param("keywords") String keywords);

    List<Memo> getMemoList(Long userId);

    Integer countMemoByUserId(Long userId);
}
