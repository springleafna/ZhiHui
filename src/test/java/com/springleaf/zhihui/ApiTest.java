package com.springleaf.zhihui;

import com.springleaf.zhihui.utils.PasswordUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.redisson.api.RBucket;
import org.redisson.api.RedissonClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.DigestUtils;

import java.util.concurrent.TimeUnit;

@SpringBootTest
@Slf4j
public class ApiTest {

    @Resource
    private RedissonClient redissonClient;
    @Test
    public void test(){
        // 写入测试数据
        RBucket<String> bucket = redissonClient.getBucket("test-key");
        bucket.set("test-value", 60, TimeUnit.SECONDS);

        // 读取数据
        System.out.println("写入成功，当前值: " + bucket.get());
    }
}
