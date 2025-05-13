package com.springleaf.zhihui.model.vo.longtermtask;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 返回给前端的长期任务VO实体类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LongTermTaskVO {

    private Integer longTerTaskId; // 任务ID

    private Integer categoryId; // 所属任务类ID

    private String taskName; // 任务名称

    private String description; // 任务描述

    private Date dueDate; // 截止时间

    private Integer priority; // 优先级(0:低 1:中 2:高)

    private Integer completed; // 完成状态(0:未完成 1:已完成)

}
