package com.kaustav.ai.rag_basic.service.impl;

import com.kaustav.ai.rag_basic.service.AIProviderService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;
import reactor.core.publisher.Flux;

import java.util.Optional;

@Component
public class OpenAPIService implements AIProviderService {

    final ChatClient openApiClient;

    OpenAPIService(@Qualifier("openAIChatClient") ChatClient openApiClient)
    {
        this.openApiClient = openApiClient;
    }

    @Override
    public String getBasicResponse(String systemPrompt, String userPrompt) {

        Assert.hasText(userPrompt, "User prompt must not be empty");

        return openApiClient.prompt()
                .system(Optional.ofNullable(systemPrompt).orElse(""))
                .user(userPrompt)
//                .advisors(new SimpleLoggerAdvisor())
                .call()
                .content();

    }

    @Override
    public Flux<String> getStreamResponse(String systemPrompt, String userPrompt) {
        Assert.hasText(userPrompt, "User prompt must not be empty");

        return openApiClient.prompt()
                .system(Optional.ofNullable(systemPrompt).orElse(""))
                .user(userPrompt)
                .stream()
                .content();
    }
}
