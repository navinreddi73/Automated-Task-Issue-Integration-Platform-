package com.dev.project.dev.project;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Repository
public interface AttachmentRepositry extends JpaRepository<Attachment,Long> {

    @Autowired
   private CloudinaryStorageService storageService;

    @Autowired
    private AttachmentRepositry attachmentRepo;

    @Transactional
    public Attachment upload(Long issueId, MultipartFile file,String uploadedBy){

        String url = storageService.store(file,"issue/"+issueId);
        Attachment attach= new Attachment();
        attach.setIssueId(issueId);
        attach.setFileName(file.getOriginalFilename());
        attach.setContentype(file.getContentType());
        attach.setFileSize(file.getSize());
        attach.setStoragePath(url);
        attach.setUploadedBy(uploadedBy);

        return attachmentRepo.save(attachment);

    }

    public byte[]download(Long id) {
        Attachment att = attachmentRepo.findById(id).orElseThrow(()->new RuntimeException("Attachment not found"));

        return storageService.read(att.getStoragwPath());


    }

    public String getDownloadByFileName(Long id) {
        return attachmentRepo.findById(id).map(Attachment ::getFilename).orElse("file");

    }

    public String getContentTyoe(Long id){
        return attachmentRepo.findById(id).map(Attachment::getContentType).orElse("application ")
    }


}
