package com.dev.project.dev.project;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import static org.springframework.web.servlet.function.RequestPredicates.contentType;

@RestController
@RequestMapping("/api/file_upload")
public class AttachmentController {

    @Autowired
    private AttachmentRepositry attachmentService;

    @PostMapping
    public ResponseEntity<?> uploadFile(@RequestParam Long IssueId,@RequestParam MultipartFile file,@RequestParam MultipartFile[] files) {
        Attachment saved =  attachmentService();
        return ResponseEntity.ok(saved);

    }

    @GetMapping("/{id}/download")
    public ResponseEntity<byte[]> download(@PathVariable Long id){

        byte[]data =  attachmentService.download(id);
        String fileName=attachmentService.getDownloadByFileName(id);
        String contentType=attachmentService.getContentTyoe(id);

        return ResponseEntity.ok().
                header(HttpHeaders.CONTENT_DISPOSITION,"attachment: fileName=\""+fileName+"\""
                        ,contentType(MediaType.parseMediaType(contentType)).body(data));

    }
}
