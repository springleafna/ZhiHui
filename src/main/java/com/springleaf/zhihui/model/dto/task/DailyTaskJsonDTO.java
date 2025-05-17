package com.springleaf.zhihui.model.dto.task;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Time;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DailyTaskJsonDTO {

    private String title; // 任务标题

    private String description; // 任务描述

    @JsonFormat(pattern = "HH:mm:ss", timezone = "GMT+8")
    private Time startTime; // 开始时间

    @JsonFormat(pattern = "HH:mm:ss", timezone = "GMT+8")
    private Time endTime; // 结束时间

    private Integer priority; // 优先级(0:低 1:中 2:高)
}
