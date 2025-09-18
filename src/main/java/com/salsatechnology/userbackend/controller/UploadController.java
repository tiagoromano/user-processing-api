package com.salsatechnology.userbackend.controller;

import com.salsatechnology.userbackend.model.User;
import com.salsatechnology.userbackend.service.FileProcessingService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;


@RestController
@RequestMapping("/api")
@Validated
public class UploadController {
    private final FileProcessingService service;

    public UploadController(FileProcessingService s) {
        this.service = s;
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> upload(
            @RequestParam("file") @NotNull(message = "File parameter is required") MultipartFile file,
            @RequestParam("type") @NotBlank(message = "Type parameter is required and cannot be empty") String type) {
        try {
            if (file.isEmpty()) return ResponseEntity.badRequest().body("File parameter is required");
            var saved = service.process(file, type);
            return ResponseEntity.ok(saved);
        } catch (IllegalArgumentException ia) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ia.getMessage());
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
        }
    }

    @GetMapping(value = "/users", produces = {MediaType.APPLICATION_JSON_VALUE, "text/csv", "application/xml"})
    public ResponseEntity<?> getAll(@RequestParam(value = "format", required = false) String format) {
        var users = service.allUsers();
        if (format == null || format.equalsIgnoreCase("json")) {
            return ResponseEntity.ok(users);
        } else if (format.equalsIgnoreCase("csv")) {
            var sb = new StringBuilder();
            sb.append("name,email,source\n");
            for (User u : users)
                sb.append(u.getName()).append(",").append(u.getEmail()).append(",").append(u.getSource()).append("\n");
            return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=users.csv").contentType(MediaType.parseMediaType("text/csv")).body(sb.toString());
        } else if (format.equalsIgnoreCase("xml")) {
            var sb = new StringBuilder();
            sb.append("<users>");
            for (User u : users) {
                sb.append("<user>");
                sb.append("<id>").append(u.getId()).append("</id>");
                sb.append("<name>").append(escapeXml(u.getName())).append("</name>");
                sb.append("<email>").append(escapeXml(u.getEmail())).append("</email>");
                sb.append("<source>").append(u.getSource()).append("</source>");
                sb.append("</user>");
            }
            sb.append("</users>");
            return ResponseEntity.ok().contentType(MediaType.APPLICATION_XML).body(sb.toString());
        } else return ResponseEntity.badRequest().body("Unsupported format: " + format);
    }

    private String escapeXml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}
