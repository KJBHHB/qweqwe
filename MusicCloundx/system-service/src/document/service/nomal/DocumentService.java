package document.service.nomal;

import document.domain.DocumentFile;
import document.persistence.IDocumentPersistence;
import document.service.IDocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.List;

@Service
public class DocumentService implements IDocumentService {
    @Autowired
    private IDocumentPersistence documentPersistence;

    @Override
    public void addDocumentFile(DocumentFile documentFile, InputStream inputStream) {
        this.documentPersistence.saveDocumentFile(documentFile,inputStream);
    }

    @Override
    public DocumentFile getDocumentFile(String docId) {
        return this.documentPersistence.getDocumentFile(docId);
    }

    @Override
    public Resource getFileResource(String docId) {
        DocumentFile documentFile=this.documentPersistence.getDocumentFile(docId);
        String fileId=documentFile.getFileId();
        return this.documentPersistence.getFileResource(fileId);
    }

    @Override
    public void deleteDocumentFile(String businessType, String businessId) {
        this.documentPersistence.deleteDocumentFile(businessType,businessId);
    }

    @Override
    public List<DocumentFile> findDocumentFile(String businessType, String businessId) {
        return this.documentPersistence.findDocumentFile(businessType,businessId);
    }
}
