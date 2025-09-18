package com.salsatechnology.userbackend.service;

import com.salsatechnology.userbackend.dto.UserDTO;
import com.salsatechnology.userbackend.model.User;
import com.salsatechnology.userbackend.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class FileProcessingService {
    private final List<FileProcessor> processors;
    private final UserRepository repo;
    private final Map<String, FileProcessor> processorMap;

    public FileProcessingService(List<FileProcessor> processors, UserRepository repo) {
        this.processors = processors;
        processorMap = processors.stream().collect(Collectors.toMap(FileProcessor::sourceType, Function.identity()));
        this.repo = repo;
    }

    public List<User> process(MultipartFile file, String type) throws Exception {
        if (processors.stream().filter(p -> p.sourceType().equalsIgnoreCase(type)).findFirst().isEmpty()) {
            throw new IllegalArgumentException("Unsupported file type: " + type);
        }

        try (InputStream is = file.getInputStream()) {
            var dtos = processorMap.get(type.toLowerCase()).parse(is);
            var saved = new ArrayList<User>();
            for (var d : dtos) {
                if (d.name == null || d.email == null) continue;
                User u = new User(d.name, d.email, type);
                saved.add(repo.save(u));
            }
            return saved;
        }
    }

    public List<User> allUsers() {
        return repo.findAll();
    }
}
