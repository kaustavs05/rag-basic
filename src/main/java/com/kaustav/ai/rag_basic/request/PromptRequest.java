package com.kaustav.ai.rag_basic.request;

import jakarta.validation.constraints.NotBlank;

public record PromptRequest (
    String systemPrompt,
    @NotBlank String userPrompt
) {}