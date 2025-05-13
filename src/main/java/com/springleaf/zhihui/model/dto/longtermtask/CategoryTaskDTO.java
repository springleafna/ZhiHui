package com.springleaf.zhihui.model.dto.longtermtask;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryTaskDTO {

    private String categoryName;

    private Integer groupId;    // 所属任务组
}
