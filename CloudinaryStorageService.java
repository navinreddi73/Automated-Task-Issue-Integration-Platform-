package com.dev.project.dev.project;


import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;


@Service
public class CloudinaryStorageService {

    @Autowired
    private CloudinaryConfig cloudinaryConfig;


    public String store(MultipartFile file ,String folder) {

        try{

            Map uploadResult=cloudinaryConfig.upload().upload(file,getBytes(),
                    ObjectUtils.asMap("folder",folder,"resource_type","auto"));

            return (String)  uploadResult.get("source_url");

        } catch (IOException e) {

            throw new RuntimeException("File upload failed",e);



        }
    }
    @SneakyThrows
    public byte[] read(String storagePath){
        try {
            URL url = new URL(storagePath);
            URLConnection connect = url.openConnection();
            connect.setConnectTimeout(5000);
            connect.setReadTimeout(5000);
        }
        return new byte[0];
    }

}
