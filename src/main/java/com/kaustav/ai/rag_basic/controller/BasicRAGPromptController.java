package com.kaustav.ai.rag_basic.controller;

import com.kaustav.ai.rag_basic.processor.RAGBasicServiceProcessor;
import com.kaustav.ai.rag_basic.request.PromptRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/rag")
public class BasicRAGPromptController {

    @Autowired
    private RAGBasicServiceProcessor ragBasicServiceProcessor;

    @PostMapping(path = "/basic", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.TEXT_PLAIN_VALUE)
    public Mono<String> getAugmentedPromptResponse(@RequestBody @Valid PromptRequest promptRequest,
                                                   @RequestParam(required = true) @NotBlank String filename) {

        return Mono.just(ragBasicServiceProcessor.generateRAGResponseFromCustomContext(promptRequest.systemPrompt(), promptRequest.userPrompt(), filename));
    }

    @PostMapping(path = "/stream", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.TEXT_PLAIN_VALUE)
    public Flux<String> streamAugmentedPromptResponse(@RequestBody @Valid PromptRequest promptRequest,
                                                      @RequestParam(required = true) @NotBlank String filename) {

        return ragBasicServiceProcessor.streamRAGResponseFromCustomContext(promptRequest.systemPrompt(), promptRequest.userPrompt(), filename);
    }
}
