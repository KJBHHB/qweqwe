package document.api;

import commons.mvc.WebResult;
import document.domain.DocumentFile;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.service.annotation.DeleteExchange;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

import java.util.List;
@HttpExchange("/document/api")
public interface IDocumentClient {
    @PostExchange("/addDocumentFile")
    public WebResult<DocumentFile> addDocumentFile(String businessType,String businessId,MultipartFile fileContent);
    @DeleteExchange("/deleteDocumentFile")
    public WebResult<Void> deleteDocumentFile(String businessType,String businessId);
    @GetExchange("/findDocumentFile")
    public WebResult<List<DocumentFile>> findDocumentFile(String businessType, String businessId);
}
