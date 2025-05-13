package com.springleaf.zhihui;

import com.springleaf.zhihui.mapper.GroupTaskMapper;
import com.springleaf.zhihui.model.entity.GroupTask;
import com.springleaf.zhihui.service.LongTermTaskService;
import com.springleaf.zhihui.utils.PasswordUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.redisson.api.RBucket;
import org.redisson.api.RedissonClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.DigestUtils;

import java.util.List;
import java.util.concurrent.TimeUnit;

@SpringBootTest
@Slf4j
public class ApiTest {

    @Resource
    private RedissonClient redissonClient;
    @Resource
    private LongTermTaskService longTermTaskService;
    @Resource
    private GroupTaskMapper groupTaskMapper;
    @Test
    public void test(){
        List<GroupTask> groupTasks = groupTaskMapper.listGroupTask(1l);
        System.out.println(groupTasks);
    }
}
