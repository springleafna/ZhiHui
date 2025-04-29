package com.springleaf.zhihui.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Time;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DailyTaskDTO {

    private Integer userId; // 所属用户ID

    private Date taskDate; // 任务日期

    private String title; // 任务标题

    private String description; // 任务描述

    private Time startTime; // 开始时间

    private Time endTime; // 结束时间

    private Integer priority; // 优先级(0:低 1:中 2:高)

}
