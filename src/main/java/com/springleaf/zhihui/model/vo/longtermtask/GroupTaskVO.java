package com.springleaf.zhihui.model.vo.longtermtask;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 返回给前端的任务组VO对实体类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GroupTaskVO {

    private Integer groupId;

    private String groupName; // 组名称

    private Long userId; // 所属用户ID

    private List<CategoryTaskVO> categoryTaskVOList;    // 包含的任务类列表
}