package document.rest;

import commons.mvc.WebResult;
import document.domain.DocumentFile;
import document.service.IDocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/document")
public class DocumentController {
    @Autowired
    private IDocumentService documentService;

    @GetMapping("/downloadDocumentFile")
    public ResponseEntity<Resource> downloadDocumentFile(String docId) {
        DocumentFile documentFile=this.documentService.getDocumentFile(docId);
        Resource body=this.documentService.getFileResource(docId);
        HttpHeaders headers=new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType(documentFile.getContentType()));
        String fileName=documentFile.getFileName();
        String encodedFileName=URLEncoder.encode(fileName, StandardCharsets.UTF_8);
        ContentDisposition contentDisposition=ContentDisposition.inline().filename(encodedFileName).build();
        headers.setContentDisposition(contentDisposition);
        return ResponseEntity.ok().headers(headers).body(body);
    }
}
