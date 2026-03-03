package com.example.collabdoc.repository;

import com.example.collabdoc.model.entity.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface AssetRepository extends JpaRepository<Asset, UUID> {
    List<Asset> findByDocumentId(UUID documentId);
}
