package com.springleaf.zhihui.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 个人笔记实体类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Note {

    /**
     * 笔记ID
     */
    private Long noteId;

    /**
     * 所属用户ID
     */
    private Long userId;

    /**
     * 所属分类ID
     */
    private Long noteCategoryId;

    /**
     * 笔记标题
     */
    private String title;

    /**
     * 笔记内容(Markdown格式)
     */
    private String content;

    /**
     * 状态(0:草稿 1:已发布 2:私密)
     */
    private Integer status;

    /**
     * 是否置顶(0:否 1:是)
     */
    private Integer topFlag;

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

