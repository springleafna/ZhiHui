package com.springleaf.zhihui.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GroupTaskDTO {

    private String groupName; // 组名称

    private Integer userId; // 所属用户ID
}
