package com.springleaf.zhihui.model.vo.quadrant;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class QuadrantTaskVO {

    private Integer quadrantTaskId; // 象限任务ID

    private Integer taskId; // 每日任务/长期任务id

    private String title; // 任务标题

    private String description; // 任务描述

    private Integer quadrantType; // 象限类型(1:紧急重要 2:紧急不重要 3:不紧急重要 4:不紧急不重要)

    private Date dueDate; // 截止日期

    private Integer taskType; // 任务类型 0/每日任务 1/长期任务

}
