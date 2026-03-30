package com.clara.ops.challenge.document_management_service_challenge.application.usecase.impl;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.clara.ops.challenge.document_management_service_challenge.adapters.in.web.dto.DocumentResponse;
import com.clara.ops.challenge.document_management_service_challenge.adapters.in.web.mapper.DocumentResponseMapper;
import com.clara.ops.challenge.document_management_service_challenge.application.dto.UploadDocumentCommand;
import com.clara.ops.challenge.document_management_service_challenge.domain.model.Document;
import com.clara.ops.challenge.document_management_service_challenge.domain.repository.DocumentRepository;
import com.clara.ops.challenge.document_management_service_challenge.domain.storage.FileStorage;
import java.io.InputStream;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
class UploadDocumentUseCaseImplTest {

  @Mock private DocumentRepository documentRepository;

  @Mock private FileStorage fileStorage;

  @Mock private DocumentResponseMapper mapper;

  @InjectMocks private UploadDocumentUseCaseImpl useCase;

  @Test
  void shouldUploadPdfSuccessfully() {

    InputStream inputStream = mock(InputStream.class);

    UploadDocumentCommand command =
        new UploadDocumentCommand(
            "user1", "doc.pdf", List.of("tag1"), inputStream, 100L, "application/pdf");

    Document saved =
        Document.of("user1", "doc.pdf", List.of("tag1"), "user1/doc.pdf", 100L, "application/pdf");

    DocumentResponse savedResponse =
        new DocumentResponse(
            saved.id(),
            saved.user(),
            saved.documentName(),
            saved.tags(),
            saved.fileSize(),
            saved.fileType(),
            saved.createdAt());

    when(documentRepository.save(any())).thenReturn(saved);
    when(mapper.toResponse(saved)).thenReturn(savedResponse);

    DocumentResponse response = useCase.execute(command);

    verify(fileStorage).upload(inputStream, 100L, "user1/doc.pdf", "application/pdf");
    verify(documentRepository).save(any());

    assertThat(response).isNotNull();
  }

  @Test
  void shouldThrowExceptionWhenNotPdf() {

    UploadDocumentCommand command =
        new UploadDocumentCommand(
            "user1", "doc.txt", List.of(), mock(InputStream.class), 100L, "text/plain");

    assertThatThrownBy(() -> useCase.execute(command))
        .isInstanceOf(RuntimeException.class)
        .hasMessage("Only PDF files are allowed");

    verifyNoInteractions(fileStorage);
    verifyNoInteractions(documentRepository);
  }
}
