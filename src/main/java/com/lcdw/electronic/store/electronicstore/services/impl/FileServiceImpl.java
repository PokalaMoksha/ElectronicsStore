package com.lcdw.electronic.store.electronicstore.services.impl;

import com.lcdw.electronic.store.electronicstore.exceptions.BadApiRequest;
import com.lcdw.electronic.store.electronicstore.services.FileService;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;


@Service
public class FileServiceImpl implements FileService {

    @Override
    public String uploadFile(MultipartFile file, String path) throws IOException{
        String originalFileName=file.getOriginalFilename();
        String fileName= UUID.randomUUID().toString();
        String extension=originalFileName.substring(originalFileName.lastIndexOf("."));
        String fileNameWithExtension=fileName+extension;
        String fullPathWithFileName=path+ File.separator+fileNameWithExtension;
        if (extension.equalsIgnoreCase(".jpg") ||
                extension.equalsIgnoreCase(".png") ||
                extension.equalsIgnoreCase(".jpeg")) {
            File folder = new File(path);
            if (!folder.exists()) {
                folder.mkdirs();
            }

            // saving file
            Files.copy(file.getInputStream(), Paths.get(fullPathWithFileName));
            return fileNameWithExtension;


        }
        else
        {
            throw new BadApiRequest("Bad Request");
        }

    }

    @Override
    public InputStream getResource(String path, String name) throws IOException{
        String fullPath=path+File.separator+name;
        InputStream inputStream= new FileInputStream(fullPath);
        return inputStream;
    }
}


