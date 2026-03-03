package com.example.collabdoc.model.engine;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Delta {
    private OperationType type;
    private Integer position;
    private String content; // Character for insert, empty for delete
    private Integer version;
    private String userId;
}
