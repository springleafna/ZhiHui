package com.springleaf.zhihui.model.vo.dailyTask;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 用户某天完成和未完成的任务列表
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DailyTaskListVO {
    /**
     * 用户当天已完成的任务列表
     */
    private List<DailyTaskVO> dailyTaskCompletedVOList;

    /**
     * 用户当天未完成的任务列表
     */
    private List<DailyTaskVO> dailyTaskNotCompletedVOList;

}
