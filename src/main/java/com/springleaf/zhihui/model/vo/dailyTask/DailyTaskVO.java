package com.springleaf.zhihui.model.vo.dailyTask;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Time;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DailyTaskVO {

    private Integer dailyTaskId; // 每日任务ID

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date taskDate; // 任务日期

    private String title; // 任务标题

    private String description; // 任务描述

    @JsonFormat(pattern = "HH:mm:ss", timezone = "GMT+8")
    private Time startTime; // 开始时间

    @JsonFormat(pattern = "HH:mm:ss", timezone = "GMT+8")
    private Time endTime; // 结束时间

    private Integer completed; // 完成状态(0:未完成 1:已完成)

    private Integer priority; // 优先级(0:低 1:中 2:高)
}
