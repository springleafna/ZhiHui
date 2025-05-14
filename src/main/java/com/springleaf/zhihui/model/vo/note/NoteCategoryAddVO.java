package com.springleaf.zhihui.model.vo.note;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NoteCategoryAddVO {

    /**
     * 分类ID
     */
    private Long noteCategoryId;

    /**
     * 分类名称
     */
    private String categoryName;
}
