package com.springleaf.zhihui.mapper;

import com.springleaf.zhihui.model.entity.LongTermTask;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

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

    /**
     * 根据任务类id集合批量获取长期任务集合
     */
    List<LongTermTask> batchSelectByCategoryIds(List<Integer> categoryIds);

    /**
     * 更新任务状态为完成/未完成
     */
    void updateLongTermTaskCompleted(@Param("longTermTaskId") Integer longTermTaskId, @Param("completed") Integer completed);

    /**
     * 删除某个任务类下的所有长期任务
     */
    void deleteTaskByCategoryId(Integer categoryId);

    /**
     * 软删除每个任务类ID下的所有任务
     */
    void deleteTaskByCategoryIdList(List<Integer> categoryIdList);

    /**
     * 获取用户所有未完成长期任务数
     * TODO 由于长期任务未添加用户Id字段，所有查询稍显麻烦，后续添加用户Id字段
     */
    Integer countAllLongTermTask(Long userId);

    /**
     * 批量插入长期任务
     */
    void saveLongTermTaskList(List<LongTermTask> longTermTaskList);
}
