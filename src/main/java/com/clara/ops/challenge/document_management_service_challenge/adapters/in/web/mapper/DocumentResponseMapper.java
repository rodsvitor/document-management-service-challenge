package com.clara.ops.challenge.document_management_service_challenge.adapters.in.web.mapper;

import com.clara.ops.challenge.document_management_service_challenge.adapters.in.web.dto.DocumentResponse;
import com.clara.ops.challenge.document_management_service_challenge.domain.model.Document;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DocumentResponseMapper {

  DocumentResponse toResponse(Document document);
}
