package com.springleaf.zhihui.tools;

import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.Map;

public class SummarizeTaskPrompt {
    /**
     * 生成每日任务总结的提示词
     */
    public static Prompt generatePrompt() throws IOException {
        // 获取当前日期
        LocalDate today = LocalDate.now();
        // 获取今天是星期几（英文）
        DayOfWeek dayOfWeek = today.getDayOfWeek();
        // 获取中文星期几
        String dayOfWeekChinese = dayOfWeek.getDisplayName(TextStyle.FULL, Locale.CHINA);

        ClassPathResource resource = new ClassPathResource("/prompt/summarize-task-template.txt");
        String template = new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        Prompt promptTemplate = new PromptTemplate(template).create(Map.of("today",today,
                "dayOfWeek",dayOfWeekChinese,
                "jsonInput", """
                        {
                          "date": "日期",
                          "tasks": [
                            {
                              "title": "任务名称",
                              "description": "任务描述",
                              "startTime": "开始时间",
                              "endTime": "结束时间",
                              "priority": "优先级",
                              "completed": "完成状态"
                            }
                          ]
                        }""",
                "jsonOutput", """
                        {
                          "date": "2025-05-17",
                          "tasks": [
                            {
                              "title": "完成AI总结功能",
                              "priority": "高",
                              "completed": false
                            }
                          ]
                        }"""));

        return promptTemplate;
    }
}
