package com.kaustav.ai.rag_basic.request;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

public record BasicIndexingRequestFromFilesystem(
        @NotBlank String path,
        @NotBlank String outputFileName,
        boolean appendIfOutputFileExists,
        List<String> keywords
) {
}
