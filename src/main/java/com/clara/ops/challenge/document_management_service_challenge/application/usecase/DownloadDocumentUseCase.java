package com.clara.ops.challenge.document_management_service_challenge.application.usecase;

import java.util.UUID;

public interface DownloadDocumentUseCase {

  String execute(UUID documentId);
}
