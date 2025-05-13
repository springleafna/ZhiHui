package com.springleaf.zhihui.model.vo.longtermtask;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryTaskVO {

    private Integer categoryId; // 任务类ID

    private Integer groupId; // 所属任务组ID

    private String categoryName; // 分类名称

    private List<LongTermTaskVO> longTermTaskDTOList; // 包含的任务列表

}
