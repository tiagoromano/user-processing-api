package com.salsatechnology.userbackend.service;

import java.io.InputStream;
import java.util.List;

import com.salsatechnology.userbackend.dto.UserDTO;

public interface FileProcessor {
    List<UserDTO> parse(InputStream is) throws Exception;

    String sourceType();
}
