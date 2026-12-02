package com.example.restservice.ai;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@RestController
@RequestMapping("/api/assistant")
public class PensionAssistantController {

    private final ChatClient assistant;

    public PensionAssistantController(ChatClient pensionAssistant) {
        this.assistant = pensionAssistant;
    }

    public record Question(@NotBlank @Size(max = 2000) String question) {}

    public record Answer(String answer) {}

    public record PensionExplanation(
            String topic,
            String summary,
            List<String> keyPoints,
            List<String> questionsToAskAnAdvisor) {}

    @GetMapping("/ask")
    public Answer ask(@RequestParam(name = "q") String question) {
        return new Answer(assistant.prompt().user(question).call().content());
    }

    @PostMapping("/ask")
    public Answer askPost(@Valid @RequestBody Question request) {
        return new Answer(assistant.prompt().user(request.question()).call().content());
    }

    @GetMapping("/explain")
    public PensionExplanation explain(@RequestParam(name = "topic") String topic) {
        return assistant.prompt()
                .user(u -> u.text("Explain this pension topic: {topic}").param("topic", topic))
                .call()
                .entity(PensionExplanation.class);
    }
}
