package com.springleaf.zhihui.controller;

import com.springleaf.zhihui.common.Result;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    @Resource
    private ChatClient chatClient;

    @GetMapping("/task")
    public Result<String> Generate(@RequestParam String prompt) throws IOException {

        ClassPathResource resource = new ClassPathResource("/prompt-template.txt");
        String template = new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        Prompt promptTemplate = new PromptTemplate(template).create(Map.of("jsonTemplate", """
                {
                  "dailyTask": [{
                    "title": "(每日任务标题，必填)",
                    "description": "每日任务描述，选填",
                    "startTime": "开始时间，选填(日期格式必须HH:mm)",
                    "endTime": "结束时间，选填(必须>startTime, HH:mm)",
                    "priority": "任务紧急程度，必填(0(低)/1(中)/2(高))"
                  }],
                  "longTermTask": [{
                    "taskName": "(长期任务名称，必填)",
                    "description": "长期任务描述，选填",
                    "dueDate": "截止日期，选填(日期格式必须yyyy-MM-dd HH:mm:ss)，如果用户没有说明具体时间则为空，不要自行随机设置",
                    "priority": "任务紧急程度，必填(0(低)/1(中)/2(高))"
                  }]
                }""","json1", """
                {
                  "dailyTask": [{
                    "title": "写周报",
                    "priority": 2
                  }],
                  "longTermTask": [{
                    "taskName": "准备周末比赛",
                    "priority": 1
                  }]
                }""", "json2", """
                {
                  "longTermTask": [{
                    "taskName": "复习备考",
                    "priority": 2
                  }]
                }"""));

        String content = chatClient.prompt(promptTemplate).user(prompt).call().content();
        System.out.println(content);

        return Result.success(content);
    }
}
