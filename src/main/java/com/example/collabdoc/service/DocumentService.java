package com.example.collabdoc.service;

import com.example.collabdoc.model.dto.DocumentDto;
import com.example.collabdoc.model.entity.Document;
import com.example.collabdoc.repository.DocumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DocumentService {

    @Autowired
    private DocumentRepository documentRepository;

    public List<DocumentDto> getAllDocuments() {
        return documentRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public DocumentDto createDocument(String title) {
        Document doc = Document.builder()
                .title(title)
                .currentContent("")
                .version(0)
                .build();
        return convertToDto(documentRepository.save(doc));
    }

    public DocumentDto getDocument(UUID id) {
        Document doc = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));
        return convertToDto(doc);
    }

    @Transactional
    public void updateSnapshot(UUID id, String content, Integer version) {
        Document doc = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));
        doc.setCurrentContent(content);
        doc.setVersion(version);
        documentRepository.save(doc);
    }

    private DocumentDto convertToDto(Document doc) {
        return DocumentDto.builder()
                .id(doc.getId())
                .title(doc.getTitle())
                .currentContent(doc.getCurrentContent())
                .version(doc.getVersion())
                .updatedAt(doc.getUpdatedAt())
                .build();
    }
}
