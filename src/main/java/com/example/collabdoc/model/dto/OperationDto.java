package com.example.collabdoc.model.dto;

import com.example.collabdoc.model.engine.OperationType;
import lombok.Data;

@Data
public class OperationDto {
    private String documentId;
    private OperationType op;
    private Integer pos;
    private String charVal; // 'char' is a reserved keyword in Java
    private Integer version;
}
