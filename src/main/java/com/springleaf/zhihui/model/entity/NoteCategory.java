package com.springleaf.zhihui.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 笔记分类实体类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class NoteCategory {

    /**
     * 分类ID
     */
    private Long noteCategoryId;

    /**
     * 所属用户ID
     */
    private Long userId;

    /**
     * 分类名称
     */
    private String categoryName;

    /**
     * 是否默认分类(0:否 1:是)
     */
    private Integer defaultFlag;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标记(0:正常 1:删除)
     */
    private Integer deleted;
}
