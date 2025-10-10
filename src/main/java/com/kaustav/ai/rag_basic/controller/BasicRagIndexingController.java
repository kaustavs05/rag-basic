package com.kaustav.ai.rag_basic.controller;

import com.kaustav.ai.rag_basic.indexing.service.RAGBasicIndexingService;
import com.kaustav.ai.rag_basic.request.BasicIndexingRequestFromFilesystem;
import com.kaustav.ai.rag_basic.request.BasicIndexingRequestFromURL;
import com.kaustav.ai.rag_basic.response.BasicIndexingResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/basic/rag/")
public class BasicRagIndexingController {

    @Autowired
    private RAGBasicIndexingService ragBasicIndexingService;

    @PostMapping(value = "fs/index", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<BasicIndexingResponse> indexFromFileSystem(@RequestBody BasicIndexingRequestFromFilesystem indexingRequestFromFilesystem) {
        var indexedDocuments = ragBasicIndexingService.indexDocumentFromFilesystem(
                indexingRequestFromFilesystem.path(),
                indexingRequestFromFilesystem.outputFileName(),
                indexingRequestFromFilesystem.appendIfOutputFileExists(),
                indexingRequestFromFilesystem.keywords());

        var response = new BasicIndexingResponse(
                true,
                "Successfully indexed " + indexedDocuments.size() + " documents"
        );
        return Mono.just(response);
    }

    @PostMapping(value = "url/index", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<BasicIndexingResponse> indexFromURL(@RequestBody BasicIndexingRequestFromURL indexingRequestFromURL) {
        var indexedDocuments = ragBasicIndexingService.indexDocumentFromURL(
                indexingRequestFromURL.url(),
                indexingRequestFromURL.outputFileName(),
                indexingRequestFromURL.appendIfOutputFileExists(),
                indexingRequestFromURL.keywords()
        );

        var response = new BasicIndexingResponse(
                true,
                "Successfully indexed " +indexedDocuments.size()+ " documents"
        );

        return Mono.just(response);
    }
}
