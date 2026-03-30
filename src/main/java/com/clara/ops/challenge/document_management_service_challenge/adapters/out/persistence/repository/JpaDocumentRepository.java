package com.clara.ops.challenge.document_management_service_challenge.adapters.out.persistence.repository;

import com.clara.ops.challenge.document_management_service_challenge.adapters.out.persistence.mapper.DocumentMapperORM;
import com.clara.ops.challenge.document_management_service_challenge.domain.model.Document;
import com.clara.ops.challenge.document_management_service_challenge.domain.repository.DocumentRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JpaDocumentRepository implements DocumentRepository {

  private final SpringDataDocumentJpaRepository jpaRepository;
  private final DocumentMapperORM documentMapperORM;

  @Override
  public Document save(Document document) {
    var entity = documentMapperORM.toEntity(document);
    var saved = jpaRepository.save(entity);
    return documentMapperORM.toDomain(saved);
  }

  @Override
  @Transactional
  public Optional<Document> findById(UUID id) {
    return jpaRepository.findById(id).map(documentMapperORM::toDomain);
  }

  @Override
  @Transactional
  public Page<Document> search(
      String user, String documentName, List<String> tags, Pageable pageable) {

    var spec = DocumentSpecification.withFilters(user, documentName, tags);

    return jpaRepository.findAll(spec, pageable).map(documentMapperORM::toDomain);
  }
}
