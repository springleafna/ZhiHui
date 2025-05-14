package com.springleaf.zhihui.model.vo.note;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NoteCategoryVO {

    /**
     * 分类ID
     */
    private Long noteCategoryId;

    /**
     * 分类名称
     */
    private String categoryName;

    /**
     * 该类别下的笔记数量
     */
    private Integer noteNum;

}
