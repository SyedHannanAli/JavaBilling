package com.example.billing.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class DocumentService {

    private final Path storage = Paths.get(System.getProperty("billing.documents", "/srv/billing/documents"));

    public String store(MultipartFile file) throws IOException {
        Files.createDirectories(storage);
        Path target = storage.resolve(file.getOriginalFilename());
        file.transferTo(target);
        return target.getFileName().toString();
    }

    public byte[] read(String name) throws IOException {
        Path target = storage.resolve(name).normalize();
        if (!target.startsWith(storage.normalize()) || !Files.isRegularFile(target)) {
            throw new NotFoundException();
        }
        return Files.readAllBytes(target);
    }
}
