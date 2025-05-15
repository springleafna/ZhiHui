package com.springleaf.zhihui.model.dto.dailyTask;

import com.fasterxml.jackson.annotation.JsonFormat;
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

    @JsonFormat(pattern = "HH:mm:ss", timezone = "GMT+8")
    private Date startTime;

    @JsonFormat(pattern = "HH:mm:ss", timezone = "GMT+8")
    private Date endTime;

}
