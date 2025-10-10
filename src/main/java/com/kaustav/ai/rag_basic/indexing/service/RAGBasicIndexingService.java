package com.kaustav.ai.rag_basic.indexing.service;

import com.kaustav.ai.rag_basic.indexing.reader.RAGTikaDocumentReader;
import com.kaustav.ai.rag_basic.indexing.util.HttpResourceFetcher;
import com.kaustav.ai.rag_basic.indexing.writer.RAGDocumentFileWriter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.io.IOException;
import java.util.List;

@Service
public class RAGBasicIndexingService {

    private static final Logger LOG = LoggerFactory.getLogger(RAGBasicIndexingService.class);

    @Autowired
    private RAGTikaDocumentReader tikaDocumentReader;

    @Autowired
    private TextSplitter textSplitter;

    @Autowired
    private RAGDocumentFileWriter documentWriter;

    @Autowired
    private HttpResourceFetcher httpResourceFetcher;

    private static final String CUSTOM_KEYWORDS_METADATA_KEY = "custom_keywords";

    private void addCustomMetadata(Document document, List<String> keywords) {
        if(keywords == null || keywords.isEmpty())
            return;

        Assert.notNull(document, "Document must not be null");
        document.getMetadata().put(CUSTOM_KEYWORDS_METADATA_KEY, keywords);

    }

    private List<Document> processDocument(Resource resource, String outputFilename, boolean appendIfFileExist, List<String> keywords)
    {
        Assert.isTrue(resource != null && resource.exists(), "Resource must not be null and must exist");

        var documents = tikaDocumentReader.readFrom(resource);
        var splittedDocuments = textSplitter.split(documents);

        splittedDocuments.forEach(document -> addCustomMetadata(document, keywords));

        documentWriter.writeDocumentsToFile(splittedDocuments, outputFilename, appendIfFileExist);

        LOG.info("Document splitted into {} chunks and saved to {}", splittedDocuments.size(), outputFilename);

        return splittedDocuments;
    }

    public List<Document> indexDocumentFromFilesystem(String sourcePath, String filename, boolean appendIfFileExists, List<String> keywords) {
        var fileSystemResource = new FileSystemResource(sourcePath);

        return processDocument(fileSystemResource, filename, appendIfFileExists, keywords);
    }

    public List<Document> indexDocumentFromURL(String url, String filename, boolean appendIfFileExists, List<String> keywords) {
        try {
            var urlResource = httpResourceFetcher.fetchUrlAsResource(url);
            return processDocument(urlResource, filename, appendIfFileExists, keywords);
        }
        catch (IOException e) {
            LOG.error("Error fetching URL resource: {}", url, e);
            throw new RuntimeException(e);
        }
    }

}
