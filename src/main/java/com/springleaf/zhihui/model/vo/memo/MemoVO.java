package com.springleaf.zhihui.model.vo.memo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MemoVO {

    private Integer memoId;

    private String content;

    private Date updateTime;
}
