package com.springleaf.zhihui.model.vo.note;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NoteByCategoryVO {

    /**
     * 笔记ID
     */
    private Long noteId;

    /**
     * 所属分类ID
     */
    private Long noteCategoryId;

    /**
     * 分类名称
     */
    private String categoryName;

    /**
     * 笔记标题
     */
    private String title;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

}
