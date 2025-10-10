package com.kaustav.ai.rag_basic.indexing.reader;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RAGTikaDocumentReader {

    public List<Document> readFrom(Resource resource) {
        var tikaReader = new TikaDocumentReader(resource);

        return tikaReader.read();
    }

}
