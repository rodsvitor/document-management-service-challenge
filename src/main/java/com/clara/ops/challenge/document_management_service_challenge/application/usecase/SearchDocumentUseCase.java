package com.clara.ops.challenge.document_management_service_challenge.application.usecase;

import com.clara.ops.challenge.document_management_service_challenge.adapters.in.web.dto.DocumentResponse;
import com.clara.ops.challenge.document_management_service_challenge.application.dto.SearchDocumentQuery;
import org.springframework.data.domain.Page;

public interface SearchDocumentUseCase {

  Page<DocumentResponse> execute(SearchDocumentQuery query);
}
