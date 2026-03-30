package com.clara.ops.challenge.document_management_service_challenge.application.usecase;

import com.clara.ops.challenge.document_management_service_challenge.adapters.in.web.dto.DocumentResponse;
import com.clara.ops.challenge.document_management_service_challenge.application.dto.UploadDocumentCommand;

public interface UploadDocumentUseCase {
  DocumentResponse execute(UploadDocumentCommand command);
}
