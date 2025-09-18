package com.salsatechnology.userbackend.service;

import com.salsatechnology.userbackend.dto.UserDTO;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;
import org.springframework.stereotype.Component;

import java.io.*;
import java.util.*;

@Component
public class CsvFileProcessor implements FileProcessor {
    public List<UserDTO> parse(InputStream is) throws Exception {
        var list = new ArrayList<UserDTO>();
        try (CSVReader reader = new CSVReader(new java.io.InputStreamReader(is))) {
            String[] line;
            boolean header = true;
            while ((line = reader.readNext()) != null) {
                if (header) {
                    header = false;
                    continue;
                }
                if (line.length < 2) continue;
                list.add(new UserDTO(line[0].trim(), line[1].trim()));
            }
        }
        return list;
    }

    public String sourceType() {
        return "csv";
    }
}
