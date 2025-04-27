package com.springleaf.zhihui.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 任务分组实体类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GroupTask {
    private Integer groupId; // 任务组ID

    private String groupName; // 组名称

    private Integer userId; // 所属用户ID

    private Integer sortOrder = 0; // 排序序号

    private Date createTime; // 创建时间

    private Date updateTime; // 更新时间

    private Integer deleted = 0; // 删除标记(0:正常 1:删除)
}
