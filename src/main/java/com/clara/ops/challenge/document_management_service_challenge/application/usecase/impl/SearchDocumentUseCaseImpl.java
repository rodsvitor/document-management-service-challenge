package com.clara.ops.challenge.document_management_service_challenge.application.usecase.impl;

import com.clara.ops.challenge.document_management_service_challenge.adapters.in.web.dto.DocumentResponse;
import com.clara.ops.challenge.document_management_service_challenge.adapters.in.web.mapper.DocumentResponseMapper;
import com.clara.ops.challenge.document_management_service_challenge.application.dto.SearchDocumentQuery;
import com.clara.ops.challenge.document_management_service_challenge.application.usecase.SearchDocumentUseCase;
import com.clara.ops.challenge.document_management_service_challenge.domain.model.Document;
import com.clara.ops.challenge.document_management_service_challenge.domain.repository.DocumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SearchDocumentUseCaseImpl implements SearchDocumentUseCase {

  private final DocumentRepository repository;
  private final DocumentResponseMapper documentResponseMapper;

  @Override
  public Page<DocumentResponse> execute(SearchDocumentQuery query) {

    var pageable =
        PageRequest.of(
            query.page(), query.size(), Sort.by(Sort.Direction.DESC, "createdAt") // ⚠️ important
            );

    Page<Document> documentPage =
        repository.search(query.user(), query.documentName(), query.tags(), pageable);

    return documentPage.map(documentResponseMapper::toResponse);
  }
}
