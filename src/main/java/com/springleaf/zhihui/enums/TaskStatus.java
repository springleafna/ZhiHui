package com.springleaf.zhihui.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TaskStatus {

    NOT_COMPLETED(0, "任务未完成"),
    COMPLETED(1, "任务已完成");

    private final int code;
    private final String message;
}
