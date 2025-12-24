package document.rest;

import commons.mvc.WebResult;
import document.api.IDocumentClient;
import document.domain.DocumentFile;
import document.service.IDocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
@RestController
public class DocumentClientApi implements IDocumentClient {
    @Autowired
    private IDocumentService documentService;
    @Override
    public WebResult<DocumentFile> addDocumentFile(String businessType,String businessId,MultipartFile fileContent) {
        if (fileContent.isEmpty()) {
            return WebResult.createFailureWebResult("file content is empty");
        }
        try{
            DocumentFile documentFile = new DocumentFile();
            documentFile.setBusinessType(businessType);
            documentFile.setBusinessId(businessId);
            documentFile.setFileName(fileContent.getOriginalFilename());
            documentFile.setFileSize(fileContent.getSize());
            documentFile.setContentType(fileContent.getContentType());
            InputStream inputStream=fileContent.getInputStream();
            this.documentService.addDocumentFile(documentFile,inputStream);
            inputStream.close();
            return WebResult.createSuccessWebResult(documentFile);
        } catch (IOException e) {
            return WebResult.createFailureWebResult(e.getMessage());
        }
    }

    @Override
    public WebResult<Void> deleteDocumentFile(String businessType, String businessId) {
        this.documentService.deleteDocumentFile(businessType, businessId);
        return WebResult.createSuccessWebResult();
    }

    @Override
    public WebResult<List<DocumentFile>> findDocumentFile(String businessType, String businessId) {
        List<DocumentFile> files=this.documentService.findDocumentFile(businessType,businessId);
        return WebResult.createSuccessWebResult(files);
    }
}
