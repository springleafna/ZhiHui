package com.springleaf.zhihui.service;

import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.longtermtask.LongTermTaskDTO;
import com.springleaf.zhihui.model.dto.longtermtask.LongTermTaskUpdateDTO;
import com.springleaf.zhihui.model.dto.task.LongTermTaskJsonDTO;
import com.springleaf.zhihui.model.vo.longtermtask.CategoryTaskVO;
import com.springleaf.zhihui.model.vo.longtermtask.GroupTaskVO;
import com.springleaf.zhihui.model.vo.longtermtask.LongTermTaskListVO;

import java.util.List;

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

    /**
     * 获取当前用户所有长期任务
     */
    Result<List<GroupTaskVO>> listAllLongTermTask();

    /**
     * 将某条长期任务设置为完成/未完成
     */
    Result<Void> updateLongTermTaskCompleted(Integer longTermTaskId, Integer completed);

    /**
     * 获取用户所有未完成长期任务数
     */
    Result<Integer> countAllLongTermTask();

    /**
     * 使用AI生成的JSON转换为实体类的数据创建新的长期任务
     */
    void saveLongTermTaskByAI(List<LongTermTaskJsonDTO> longTermTask);
}
