package com.springleaf.zhihui.model.vo.note;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NoteVO {

    /**
     * 笔记ID
     */
    private Long noteId;

    /**
     * 笔记标题
     */
    private String title;

    /**
     * 笔记内容(Markdown格式)
     */
    private String content;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

}
