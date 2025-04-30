package com.springleaf.zhihui.service;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.domain.dto.LongTermTaskDTO;
import com.springleaf.zhihui.domain.dto.LongTermTaskUpdateDTO;
import com.springleaf.zhihui.domain.vo.LongTermTaskListVO;

public interface LongTermTaskService {
    /**
     * 根据所属任务类Id查找所有长期任务列表
     */
    Result<LongTermTaskListVO> listLongTermTask(Integer categoryId);

    /**
     * 新增长期任务
     */
    Result<Void> saveLongTermTask(LongTermTaskDTO longTermTaskDTO);

    /**
     * 根据长期任务Id删除长期任务
     */
    Result<Void> deleteLongTermTaskById(Integer longTermTaskId);

    /**
     * 修改长期任务信息
     */
    Result<Void> updateLongTermTask(LongTermTaskUpdateDTO longTermTaskUpdateDTO);

    /**
     * 获取某个所属任务类下的所有未删除长期任务数
     */
    Result<Integer> countLongTermTaskByUser(Integer categoryId);

    /**
     * 根据长期任务Id将任务设置为已完成
     */
    Result<Void> setLongTermTaskCompleted(Integer longTermTaskId);
}
