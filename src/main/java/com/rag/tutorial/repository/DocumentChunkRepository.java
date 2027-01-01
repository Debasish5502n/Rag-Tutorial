package com.rag.tutorial.repository;

import com.rag.tutorial.entity.DocumentChunkEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentChunkRepository
        extends JpaRepository<DocumentChunkEntity, Long> {
}