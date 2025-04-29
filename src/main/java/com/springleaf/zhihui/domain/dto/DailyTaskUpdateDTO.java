package com.springleaf.zhihui.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 后端接收的 修改每日任务 DTO实体类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DailyTaskUpdateDTO {

    private Integer dailyTaskId;

    private String title;

    private String description;

    private Integer priority;

    private Date startTime;

    private Date endTime;

}
