package com.clara.ops.challenge.document_management_service_challenge.application.usecase.impl;

import static org.mockito.Mockito.*;

import com.clara.ops.challenge.document_management_service_challenge.adapters.in.web.mapper.DocumentResponseMapper;
import com.clara.ops.challenge.document_management_service_challenge.application.dto.UploadDocumentCommand;
import com.clara.ops.challenge.document_management_service_challenge.domain.repository.DocumentRepository;
import com.clara.ops.challenge.document_management_service_challenge.domain.storage.FileStorage;
import java.io.InputStream;
import java.util.List;
import org.junit.jupiter.api.Test;

class UploadDocumentLargeFileTest {

  static class LargeInputStream extends InputStream {
    private final long size;
    private long position = 0;

    LargeInputStream(long size) {
      this.size = size;
    }

    @Override
    public int read() {
      if (position++ >= size) return -1;

      return 0;
    }
  }

  @Test
  void shouldHandleLargeFileStreamWithoutLoadingIntoMemory() {

    FileStorage storage = mock(FileStorage.class);
    DocumentRepository repo = mock(DocumentRepository.class);
    DocumentResponseMapper mapper = mock(DocumentResponseMapper.class);

    UploadDocumentUseCaseImpl useCase = new UploadDocumentUseCaseImpl(repo, storage, mapper);

    InputStream largeStream = new LargeInputStream(500L * 1024 * 1024);

    UploadDocumentCommand command =
        new UploadDocumentCommand(
            "user", "big.pdf", List.of("tag"), largeStream, 500L * 1024 * 1024, "application/pdf");

    useCase.execute(command);

    verify(storage).upload(any(), anyLong(), anyString(), anyString());
  }
}
