package document.domain;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.io.Serializable;
@Data
@Document("DocumentFile")
public class DocumentFile implements Serializable {
    @Id
    private String docId;
    @Field("FILE_NAME")
    private String fileName;
    @Field("FILE_SIZE")
    private long fileSize;
    @Field("CONTENT_TYPE")
    private String contentType;
    @Field("FILE_ID")
    private String fileId;
    @Field("BUSINESS_TYPE")
    private String businessType;
    @Field("BUSINESS_ID")
    private String businessId;
}
