package com.springleaf.zhihui.model.vo.longtermtask;

import com.springleaf.zhihui.model.vo.longtermtask.LongTermTaskVO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 返回给前端的 某个任务类下完成和未完成的任务列表 VO实体类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LongTermTaskListVO {

    /**
     * 已完成的任务列表
     */
    private List<LongTermTaskVO> longTermTaskCompletedVOList;

    /**
     * 未完成的任务列表
     */
    private List<LongTermTaskVO> longTermTaskNotCompletedVOList;
}
