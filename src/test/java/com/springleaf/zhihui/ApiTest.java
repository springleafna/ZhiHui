package com.springleaf.zhihui;

import com.springleaf.zhihui.mapper.DailyTaskMapper;
import com.springleaf.zhihui.mapper.GroupTaskMapper;
import com.springleaf.zhihui.mapper.LongTermTaskMapper;
import com.springleaf.zhihui.model.entity.DailyTask;
import com.springleaf.zhihui.model.entity.GroupTask;
import com.springleaf.zhihui.model.entity.LongTermTask;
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
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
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
    @Resource
    private LongTermTaskMapper longTermTaskMapper;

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

    @Test
    public void getDate() {
        // 获取当前日期
        LocalDate today = LocalDate.now();
        System.out.println("当前日期: " + today); // 格式：2025-05-16

        // 获取今天是星期几（英文）
        DayOfWeek dayOfWeek = today.getDayOfWeek();

        // 获取中文星期几
        String dayOfWeekChinese = dayOfWeek.getDisplayName(TextStyle.FULL, Locale.CHINA);
        System.out.println("今天是星期几（中文）: " + dayOfWeekChinese); // 例如：星期五
    }

    @Test
    public void beachInsertDailyTask() {
        DailyTask dailyTask = new DailyTask();
        dailyTask.setUserId(1L);
        dailyTask.setTitle("ceshi");
        dailyTask.setTaskDate(new Date("2025-05-17"));
        List<DailyTask> dailyTaskList = new ArrayList<>();
        dailyTaskList.add(dailyTask);
        dailyTaskMapper.saveDailyTaskList(dailyTaskList);
    }

    @Test
    public void beachInsertLongTermTask() {
        List<LongTermTask> longTermTaskList = new ArrayList<>();
        LongTermTask longTermTask = new LongTermTask();
        longTermTask.setTaskName("能不能行");
        longTermTask.setUserId(1L);
        longTermTask.setCategoryId(1);
        longTermTaskList.add(longTermTask);
        longTermTaskMapper.saveLongTermTaskList(longTermTaskList);
    }
}
