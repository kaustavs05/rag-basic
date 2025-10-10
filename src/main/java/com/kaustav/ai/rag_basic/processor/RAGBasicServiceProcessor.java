package com.kaustav.ai.rag_basic.processor;

import com.kaustav.ai.rag_basic.service.impl.OpenAPIService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;

@Service
public class RAGBasicServiceProcessor {

    private final static Logger LOG = LoggerFactory.getLogger(RAGBasicServiceProcessor.class);

    private static final String KEY_CUSTOM_CONTEXT = "customContext";

    private static final String KEY_QUESTION = "question";

    private PromptTemplate basicRagTemplate;

    @Autowired
    @Qualifier("openAPIService")
    private OpenAPIService openAPIService;

    RAGBasicServiceProcessor() {
        var basicPromptTemplateResource = new ClassPathResource("prompts/filesystem-rag-basic-prompt.st");
        basicRagTemplate = new PromptTemplate(basicPromptTemplateResource);
    }

    private String retrieveCustomContextFromFile(String filename) {
        try {
            return new String(Files.readAllBytes(Paths.get(filename)));
        } catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }

    private String augmentUserPromptFromCustomContext(String userPrompt, String customContext) {
        var promptPlaceholderMap = new HashMap<String, Object>();

        promptPlaceholderMap.put(KEY_CUSTOM_CONTEXT, customContext);
        promptPlaceholderMap.put(KEY_QUESTION, userPrompt);

        return basicRagTemplate.render(promptPlaceholderMap);
    }

    public String generateRAGResponseFromCustomContext(String systemPrompt, String userPrompt, String filename) {
        var retrievedCustomContext = retrieveCustomContextFromFile(filename);
        var augmentedUserPrompt= augmentUserPromptFromCustomContext(userPrompt, retrievedCustomContext);

//        LOG.info("[Sync] Augmented user prompt: {}", augmentedUserPrompt);
        return openAPIService.getBasicResponse(systemPrompt, augmentedUserPrompt);
    }

    public Flux<String> streamRAGResponseFromCustomContext(String systemPrompt, String userPrompt, String filename) {
        var retrievedCustomContext = retrieveCustomContextFromFile(filename);
        var augmentedUserPrompt= augmentUserPromptFromCustomContext(userPrompt, retrievedCustomContext);

//        LOG.info("[Stream] Augmented user prompt: {}", augmentedUserPrompt);
        return openAPIService.getStreamResponse(systemPrompt, augmentedUserPrompt);
    }
}
