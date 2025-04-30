package com.springleaf.zhihui.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 返回给前端的任务组VO对实体类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GroupTaskVO {

    private String groupName; // 组名称

    private Integer userId; // 所属用户ID

    private Integer sortOrder; // 排序序号
}