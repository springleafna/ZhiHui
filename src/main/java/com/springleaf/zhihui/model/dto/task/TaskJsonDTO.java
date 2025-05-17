package com.springleaf.zhihui.model.dto.task;

import lombok.Data;

import java.util.List;

@Data
public class TaskJsonDTO {

    private List<DailyTaskJsonDTO> dailyTask;

    private List<LongTermTaskJsonDTO> longTermTask;
}
