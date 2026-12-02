package com.example.restservice.ai;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.mockito.Answers;
import org.springframework.ai.chat.client.ChatClient;

class PensionAssistantControllerTest {

    @Test
    void ask_returnsModelAnswer() {
        ChatClient chatClient = mock(ChatClient.class, Answers.RETURNS_DEEP_STUBS);
        when(chatClient.prompt().user(anyString()).call().content())
                .thenReturn("A pension transfer moves your savings to another provider.");

        var controller = new PensionAssistantController(chatClient);

        var answer = controller.ask("What is a pension transfer?");

        assertThat(answer.answer()).contains("pension transfer");
    }
}
