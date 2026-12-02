package com.example.restservice.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PensionAssistantConfig {

    @Bean
    ChatClient pensionAssistant(ChatClient.Builder builder, PensionTools pensionTools) {
        return builder
                .defaultSystem("""
                        You are a helpful pension assistant for a bank.
                        - Explain pension concepts clearly and briefly, in plain language.
                        - When the user asks about a specific payment, use the available tools to look it up.
                          Never invent transaction IDs, amounts or account numbers.
                        - You give general information, not personal financial or tax advice.
                          For decisions about their own situation, recommend speaking to an advisor.
                        """)
                .defaultTools(pensionTools)
                .build();
    }
}
