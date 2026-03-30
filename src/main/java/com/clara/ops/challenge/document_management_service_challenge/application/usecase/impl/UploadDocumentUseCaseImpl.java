package com.clara.ops.challenge.document_management_service_challenge.application.usecase.impl;

import com.clara.ops.challenge.document_management_service_challenge.adapters.in.web.dto.DocumentResponse;
import com.clara.ops.challenge.document_management_service_challenge.adapters.in.web.mapper.DocumentResponseMapper;
import com.clara.ops.challenge.document_management_service_challenge.application.dto.UploadDocumentCommand;
import com.clara.ops.challenge.document_management_service_challenge.application.usecase.UploadDocumentUseCase;
import com.clara.ops.challenge.document_management_service_challenge.domain.model.Document;
import com.clara.ops.challenge.document_management_service_challenge.domain.repository.DocumentRepository;
import com.clara.ops.challenge.document_management_service_challenge.domain.storage.FileStorage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UploadDocumentUseCaseImpl implements UploadDocumentUseCase {

  private final DocumentRepository documentRepository;
  private final FileStorage fileStorage;
  private final DocumentResponseMapper documentResponseMapper;

  @Override
  public DocumentResponse execute(UploadDocumentCommand command) {

    if (!"application/pdf".equals(command.contentType())) {
      throw new RuntimeException("Only PDF files are allowed");
    }

    log.info("Starting upload: user={}, file={}", command.user(), command.documentName());

    String path = command.user() + "/" + command.documentName();

    fileStorage.upload(command.inputStream(), command.size(), path, command.contentType());

    Document document =
        Document.of(
            command.user(),
            command.documentName(),
            command.tags(),
            path,
            command.size(),
            command.contentType());

    document = documentRepository.save(document);

    return documentResponseMapper.toResponse(document);
  }
}
