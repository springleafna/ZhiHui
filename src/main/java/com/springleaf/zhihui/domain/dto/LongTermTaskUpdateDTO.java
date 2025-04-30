package com.springleaf.zhihui.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LongTermTaskUpdateDTO {

    private Integer longTermTaskId; // 长期任务Id

    private String taskName; // 任务名称

    private String description; // 任务描述

    private Date dueDate; // 截止时间

    private Integer priority; // 优先级(0:低 1:中 2:高)

    private Integer sortOrder; // 排序序号

}
