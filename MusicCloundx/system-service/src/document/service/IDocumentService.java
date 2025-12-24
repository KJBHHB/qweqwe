package document.service;

import document.domain.DocumentFile;
import org.springframework.core.io.Resource;

import java.io.InputStream;
import java.util.List;

public interface IDocumentService {
    void addDocumentFile(DocumentFile documentFile, InputStream inputStream);

    DocumentFile getDocumentFile(String docId);

    Resource getFileResource(String docId);

    void deleteDocumentFile(String businessType, String businessId);

    List<DocumentFile> findDocumentFile(String businessType, String businessId);
}
