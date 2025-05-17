package com.springleaf.zhihui.model.dto.task;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LongTermTaskJsonDTO {

    private String taskName; // 任务名称

    private String description; // 任务描述

    @JsonFormat(pattern = "yyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date dueDate; // 截止时间

    private Integer priority; // 优先级(0:低 1:中 2:高)
}
