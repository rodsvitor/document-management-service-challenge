package com.clara.ops.challenge.document_management_service_challenge.adapters.out.persistence.mapper;

import com.clara.ops.challenge.document_management_service_challenge.adapters.out.persistence.entity.DocumentEntity;
import com.clara.ops.challenge.document_management_service_challenge.adapters.out.persistence.entity.DocumentTagEntity;
import com.clara.ops.challenge.document_management_service_challenge.domain.model.Document;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface DocumentMapperORM {

  DocumentEntity toEntity(Document document);

  Document toDomain(DocumentEntity documentEntity);

  // =========================
  // CUSTOM MAPPINGS
  // =========================

  default DocumentTagEntity map(String tag) {
    if (tag == null) return null;

    DocumentTagEntity entity = new DocumentTagEntity();
    entity.setTag(tag);
    return entity;
  }

  default String map(DocumentTagEntity entity) {
    if (entity == null) return null;
    return entity.getTag();
  }

  @AfterMapping
  default void linkTags(@MappingTarget DocumentEntity entity) {
    if (entity.getTags() != null) {
      entity.getTags().forEach(tag -> tag.setDocument(entity));
    }
  }
}
