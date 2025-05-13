package com.springleaf.zhihui.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MemoUpdateDTO {

    private Integer memoId;

    private String content;
}
