package document.persistence.mongo.repository;

import document.domain.DocumentFile;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface DocumentFileRepository extends MongoRepository<DocumentFile,String> {

    List<DocumentFile> findByBusinessTypeAndBusinessId(String businessType, String businessId);

    void deleteByBusinessTypeAndBusinessId(String businessType, String businessId);
}
