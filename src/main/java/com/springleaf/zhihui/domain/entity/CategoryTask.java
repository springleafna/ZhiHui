package com.springleaf.zhihui.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 任务分类实体类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryTask {
    private Integer categoryId; // 任务类ID

    private Integer groupId; // 所属任务组ID

    private String categoryName; // 分类名称

    private Integer sortOrder = 0; // 排序序号

    private Date createTime; // 创建时间

    private Date updateTime; // 更新时间

    private Integer deleted = 0; // 删除标记(0:正常 1:删除)
}
