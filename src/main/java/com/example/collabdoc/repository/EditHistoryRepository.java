package com.example.collabdoc.repository;

import com.example.collabdoc.model.entity.EditHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface EditHistoryRepository extends JpaRepository<EditHistory, Long> {
    List<EditHistory> findByDocumentIdAndVersionGreaterThan(UUID documentId, Integer version);
}
