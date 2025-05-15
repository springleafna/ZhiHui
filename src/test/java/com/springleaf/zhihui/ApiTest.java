package com.springleaf.zhihui;

import com.springleaf.zhihui.mapper.DailyTaskMapper;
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

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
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
    @Resource
    private DailyTaskMapper dailyTaskMapper;
    @Test
    public void test(){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String todayStr = sdf.format(new Date());
        Date today;
        try {
            today = sdf.parse(todayStr); // 解析后时间部分为 00:00:00
        } catch (ParseException e) {
            throw new RuntimeException("日期解析失败", e);
        }


        Integer i = dailyTaskMapper.countDailyTask(1l, today);
        System.out.println("today Task:" + i);
    }
}
