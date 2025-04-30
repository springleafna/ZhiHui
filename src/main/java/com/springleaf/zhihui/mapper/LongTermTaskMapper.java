package com.springleaf.zhihui.mapper;

import com.springleaf.zhihui.domain.entity.LongTermTask;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface LongTermTaskMapper {

    /**
     * 根据所属任务类Id查找所有长期任务列表
     */
    List<LongTermTask> listLongTermTask(Integer categoryId);

    /**
     * 根据长期任务Id查找该条任务
     */
    LongTermTask getLongTermTaskById(Integer longTermTaskId);

    /**
     * 新增长期任务
     */
    int saveLongTermTask(LongTermTask longTermTask);

    /**
     * 根据长期任务Id删除长期任务
     */
    void deleteLongTermTaskById(Integer longTermTaskId);

    /**
     * 修改长期任务信息
     */
    void updateLongTermTask(LongTermTask longTermTask);

    /**
     * 获取某个所属任务类下的所有未删除长期任务数
     */
    int countLongTermTaskByUser(Integer categoryId);

    /**
     * 根据长期任务Id将任务设置为已完成
     */
    void setLongTermTaskCompleted(Integer longTermTaskId);
}
