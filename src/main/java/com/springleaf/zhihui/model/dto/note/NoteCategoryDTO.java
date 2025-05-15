package com.springleaf.zhihui.model.dto.note;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NoteCategoryDTO {

    /**
     * 分类名称
     */
    private String categoryName;
}
