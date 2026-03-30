package com.clara.ops.challenge.document_management_service_challenge.application.usecase.impl;

import com.clara.ops.challenge.document_management_service_challenge.application.usecase.DownloadDocumentUseCase;
import com.clara.ops.challenge.document_management_service_challenge.domain.repository.DocumentRepository;
import com.clara.ops.challenge.document_management_service_challenge.domain.storage.FileStorage;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DownloadDocumentUseCaseImpl implements DownloadDocumentUseCase {

  private final DocumentRepository documentRepository;
  private final FileStorage fileStorage;

  @Override
  public String execute(UUID documentId) {

    var document =
        documentRepository
            .findById(documentId)
            .orElseThrow(() -> new RuntimeException("Document not found"));

    return fileStorage.generatePresignedUrl(document.minioPath());
  }
}
