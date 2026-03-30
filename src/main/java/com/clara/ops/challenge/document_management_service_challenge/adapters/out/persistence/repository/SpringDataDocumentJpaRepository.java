package com.clara.ops.challenge.document_management_service_challenge.adapters.out.persistence.repository;

import com.clara.ops.challenge.document_management_service_challenge.adapters.out.persistence.entity.DocumentEntity;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface SpringDataDocumentJpaRepository
    extends JpaRepository<DocumentEntity, UUID>, JpaSpecificationExecutor<DocumentEntity> {}
