package com.salsatechnology.userbackend.service;

import com.salsatechnology.userbackend.dto.UserDTO;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
public class JsonFileProcessor implements FileProcessor {
    private final ObjectMapper mapper = new ObjectMapper();

    public List<UserDTO> parse(InputStream is) throws Exception {
        return mapper.readValue(is, new TypeReference<List<UserDTO>>() {});
    }

    public String sourceType() {
        return "json";
    }
}
