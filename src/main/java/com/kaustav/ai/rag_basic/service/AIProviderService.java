package com.kaustav.ai.rag_basic.service;

import reactor.core.publisher.Flux;

public interface AIProviderService {

    String getBasicResponse(String systemPrompt, String userPrompt);

    Flux<String> getStreamResponse(String systemPrompt, String userPrompt);
}
