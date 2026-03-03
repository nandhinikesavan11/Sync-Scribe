package com.example.collabdoc.model.dto;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class DocumentDto {
    private UUID id;
    private String title;
    private String currentContent;
    private Integer version;
    private LocalDateTime updatedAt;
}
