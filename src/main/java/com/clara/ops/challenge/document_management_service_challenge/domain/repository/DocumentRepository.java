package com.clara.ops.challenge.document_management_service_challenge.domain.repository;

import com.clara.ops.challenge.document_management_service_challenge.domain.model.Document;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DocumentRepository {

  Document save(Document document);

  Optional<Document> findById(UUID id);

  Page<Document> search(String user, String documentName, List<String> tags, Pageable pageable);
}
