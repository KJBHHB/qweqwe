package document.persistence.mongo;

import com.mongodb.client.gridfs.model.GridFSFile;
import document.domain.DocumentFile;
import document.persistence.IDocumentPersistence;
import document.persistence.mongo.repository.DocumentFileRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.gridfs.GridFsTemplate;
import org.springframework.stereotype.Repository;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class DocumentPersistence implements IDocumentPersistence {
    @Autowired
    private DocumentFileRepository documentFileRepository;
    @Autowired
    private GridFsTemplate gridFsTemplate;

    @Override
    public void saveDocumentFile(DocumentFile documentFile, InputStream inputStream) {
        ObjectId id=this.gridFsTemplate.store(inputStream,documentFile.getFileName(),
                documentFile.getContentType(),documentFile);
        documentFile.setFileId(id.toString());
        this.documentFileRepository.save(documentFile);
    }

    @Override
    public DocumentFile getDocumentFile(String docId) {
        return this.documentFileRepository.findById(docId).orElse(null);
    }

    @Override
    public Resource getFileResource(String fileId) {
        Query query=Query.query(Criteria.where("_id").is(fileId));
        GridFSFile gridFSFile=this.gridFsTemplate.findOne(query);
        return this.gridFsTemplate.getResource(gridFSFile);
    }

    @Override
    public void deleteDocumentFile(String businessType, String businessId) {
        List<DocumentFile> documentFiles=this.documentFileRepository.findByBusinessTypeAndBusinessId(businessType,businessId);
        List<String> fileIds=documentFiles.stream().map(DocumentFile::getFileId).collect(Collectors.toList());
        this.gridFsTemplate.delete(Query.query(Criteria.where("_id").in(fileIds)));
        this.documentFileRepository.deleteByBusinessTypeAndBusinessId(businessType,businessId);
    }

    @Override
    public List<DocumentFile> findDocumentFile(String businessType, String businessId) {
        return this.documentFileRepository.findByBusinessTypeAndBusinessId(businessType,businessId);
    }
}
