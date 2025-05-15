package com.springleaf.zhihui.model.dto.note;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NoteUpdateDTO {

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
}
