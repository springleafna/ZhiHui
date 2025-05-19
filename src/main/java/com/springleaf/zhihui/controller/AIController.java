package com.springleaf.zhihui.controller;

import com.alibaba.fastjson2.JSON;
import com.springleaf.zhihui.common.Result;
import com.springleaf.zhihui.model.dto.task.DailyTaskJsonDTO;
import com.springleaf.zhihui.model.dto.task.LongTermTaskJsonDTO;
import com.springleaf.zhihui.model.dto.task.TaskJsonDTO;
import com.springleaf.zhihui.service.DailyTaskService;
import com.springleaf.zhihui.service.LongTermTaskService;
import com.springleaf.zhihui.tools.SummarizeTaskPrompt;
import com.springleaf.zhihui.tools.TaskPrompt;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/ai")
public class AIController {

    @Resource
    private ChatClient chatClient;
    @Resource
    private DailyTaskService dailyTaskService;
    @Resource
    private LongTermTaskService longTermTaskService;

    /**
     * AI根据用户输入自动创建计划
     */
    @GetMapping("/GenerateTask")
    public Result<String> GenerateTask(@RequestParam String prompt) throws IOException {
        String content = chatClient
                .prompt(TaskPrompt.generatePrompt())
                .user(prompt)
                .call()
                .content();

        // 将AI的回答截断成两个部分
        String[] parts = TaskPrompt.getAnswer(content);
        // 第一个部分返回给前端作为回答
        String answer = parts[0];
        // 第二个部分是json数据由后端转换为实体类进行任务创建
        String json = (parts.length > 1) ? parts[1] : "";

        log.info("回答：{}", answer);
        log.info("json数据：{}", json);

        if (json != null && !json.isEmpty()) {
            // 这里要处理json数据，转换为每日任务和长期任务的实体类
            TaskJsonDTO taskJsonDTO = JSON.parseObject(json, TaskJsonDTO.class);
            List<DailyTaskJsonDTO> dailyTask = taskJsonDTO.getDailyTask();
            List<LongTermTaskJsonDTO> longTermTask = taskJsonDTO.getLongTermTask();
            log.info("获取的每日任务：{}", dailyTask);
            log.info("获取的长期任务：{}", longTermTask);
            // 创建每日任务
            if (!dailyTask.isEmpty()) {
                dailyTaskService.saveDailyTaskByAI(dailyTask);
            }
            // 创建长期任务
            if (!longTermTask.isEmpty()) {
                longTermTaskService.saveLongTermTaskByAI(longTermTask);
            }
        }

        //创建长期任务
        return Result.success(answer);
    }

    /**
     * AI总结今日计划
     */
    @GetMapping("/summarizeTask")
    public Result<String> summarizeTask(@RequestParam String prompt) throws IOException {
        String content = chatClient
                .prompt(SummarizeTaskPrompt.generatePrompt())
                .user(prompt)
                .call()
                .content();
        return Result.success(content);
    }
}
