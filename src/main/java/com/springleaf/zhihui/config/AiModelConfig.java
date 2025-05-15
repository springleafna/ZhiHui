package com.springleaf.zhihui.config;

import com.springleaf.zhihui.advisor.MyLoggerAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.PromptChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemory;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
public class AiModelConfig {

    @Bean
    public ChatClient client(ChatClient.Builder builder, ChatMemory chatMemory) throws IOException {

        // 读取文件内容
        return builder
                .defaultSystem("你的名字叫小智，是知汇项目的AI助手")
                .defaultAdvisors(   //配置拦截器
                        new PromptChatMemoryAdvisor(chatMemory),
                        new MyLoggerAdvisor()//日志拦截器
                ).build();
    }

    @Bean
    public ChatMemory chatMemory() {
        return new InMemoryChatMemory();
    }


}
