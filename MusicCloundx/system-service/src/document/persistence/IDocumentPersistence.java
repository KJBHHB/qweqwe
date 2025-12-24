package document.persistence;

import document.domain.DocumentFile;
import org.springframework.core.io.Resource;

import java.io.InputStream;
import java.util.List;

public interface IDocumentPersistence {
    void saveDocumentFile(DocumentFile documentFile, InputStream inputStream);

    DocumentFile getDocumentFile(String docId);

    Resource getFileResource(String fileId);

    void deleteDocumentFile(String businessType, String businessId);

    List<DocumentFile> findDocumentFile(String businessType, String businessId);
}
