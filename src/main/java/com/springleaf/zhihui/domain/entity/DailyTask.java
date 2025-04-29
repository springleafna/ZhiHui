package com.springleaf.zhihui.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 每日任务实体类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DailyTask {
    private Integer dailyTaskId; // 每日任务ID

    private Integer userId; // 所属用户ID

    private Date taskDate; // 任务日期

    private String title; // 任务标题

    private String description; // 任务描述

    private Time startTime; // 开始时间

    private Time endTime; // 结束时间

    private Integer completed = 0; // 完成状态(0:未完成 1:已完成)

    private Integer priority = 0; // 优先级(0:低 1:中 2:高)

    private Date createTime; // 创建时间

    private Date updateTime; // 更新时间

    private Integer deleted = 0; // 删除标记(0:正常 1:删除)
}
