package com.kaustav.ai.rag_basic.controller;

import com.kaustav.ai.rag_basic.request.PromptRequest;
import com.kaustav.ai.rag_basic.service.AIProviderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/llm")
@Validated
public class BasicPromptController {

    @Autowired
    @Qualifier("openAPIService")
    AIProviderService openAPIService;

    @PostMapping(path = "/basic", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.TEXT_PLAIN_VALUE)
    String getBasicResponse(@RequestBody @Valid PromptRequest request)
    {
        return openAPIService.getBasicResponse(request.systemPrompt(), request.userPrompt());
    }


    @PostMapping(path = "/stream", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.TEXT_PLAIN_VALUE)
    Flux<String> getStreamResponse(@RequestBody @Valid PromptRequest request)
    {
        return openAPIService.getStreamResponse(request.systemPrompt(), request.userPrompt());
    }

}
