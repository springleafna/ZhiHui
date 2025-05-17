package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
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
import java.util.Locale;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/ai")
public class AIController {

    @Resource
    private ChatClient chatClient;

    /**
     * 根据用户输入创建计划
     */
    @GetMapping("/GenerateTask")
    public Result<String> GenerateTask(@RequestParam String prompt) throws IOException {
        String content = chatClient
                .prompt(TaskPrompt.generatePrompt())
                .user(prompt)
                .call()
                .content();

        String[] parts = TaskPrompt.getAnswer(content);
        String answer = parts[0];
        String json = (parts.length > 1) ? parts[1] : "";

        log.info("回答：{}", answer);
        log.info("json数据：{}", json);
        return Result.success(answer);
    }

    /**
     * 总结今日计划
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
