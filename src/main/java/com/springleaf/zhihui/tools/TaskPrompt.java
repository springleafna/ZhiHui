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

public class TaskPrompt {

    /**
     * 生成智能任务创建的提示词
     */
    public static Prompt generatePrompt() throws IOException {
        // 获取当前日期
        LocalDate today = LocalDate.now();
        // 获取今天是星期几（英文）
        DayOfWeek dayOfWeek = today.getDayOfWeek();
        // 获取中文星期几
        String dayOfWeekChinese = dayOfWeek.getDisplayName(TextStyle.FULL, Locale.CHINA);

        ClassPathResource resource = new ClassPathResource("/prompt/generate-task-template.txt");
        String template = new String(resource.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        Prompt promptTemplate = new PromptTemplate(template).create(Map.of("today",today,
                "dayOfWeek",dayOfWeekChinese,
                "jsonTemplate", """
                {
                  "dailyTask": [{
                    "title": "(每日任务标题，必填)",
                    "description": "每日任务描述，选填",
                    "startTime": "开始时间，选填(日期格式必须HH:mm:ss)",
                    "endTime": "结束时间，选填(必须>startTime, HH:mm:ss)",
                    "priority": "任务紧急程度，必填(0(低)/1(中)/2(高))"
                  }],
                  "longTermTask": [{
                    "taskName": "(长期任务名称，必填)",
                    "description": "长期任务描述，选填",
                    "dueDate": "截止日期，选填(日期格式必须yyyy-MM-dd HH:mm:ss)，如果用户没有说明具体时间则为空，不要自行随机设置，如果对于HH:mm:ss没有明确指定，则为23:59:59",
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
        return promptTemplate;
    }

    /**
     * 获取 AI回答中返回给用户的内容 和 回答中用于后端创建任务的json
     */
    public static String[] getAnswer(String content) {
        String[] parts = new String[0];
        if (content != null) {
            parts = content.split("生成的JSON格式：", 2);
        }
        return parts;
    }
}
