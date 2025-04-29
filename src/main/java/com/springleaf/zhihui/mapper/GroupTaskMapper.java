package com.springleaf.zhihui.mapper;

import com.springleaf.zhihui.domain.entity.GroupTask;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface GroupTaskMapper {
    int insertGroupTask(GroupTask groupTask);

    int deleteGroupTaskByGroupId(@Param("groupId") Integer groupId);

    int updateGroupTask(GroupTask groupTask);

    GroupTask selectGroupTaskByGroupId(@Param("groupId") Integer groupId);

    GroupTask selectGroupTaskByGroupName(@Param("groupName") String groupName);
}
