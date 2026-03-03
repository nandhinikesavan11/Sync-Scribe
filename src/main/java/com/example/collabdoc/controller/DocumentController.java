package com.example.collabdoc.controller;

import com.example.collabdoc.model.dto.DocumentDto;
import com.example.collabdoc.service.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/docs")
public class DocumentController {

    @Autowired
    private DocumentService documentService;

    @GetMapping
    public List<DocumentDto> getAllDocuments() {
        return documentService.getAllDocuments();
    }

    @PostMapping
    public DocumentDto createDocument(@RequestParam String title) {
        return documentService.createDocument(title);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocumentDto> getDocument(@PathVariable UUID id) {
        try {
            return ResponseEntity.ok(documentService.getDocument(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
