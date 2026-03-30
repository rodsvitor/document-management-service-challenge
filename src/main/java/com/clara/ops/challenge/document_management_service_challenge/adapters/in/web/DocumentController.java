package com.clara.ops.challenge.document_management_service_challenge.adapters.in.web;

import com.clara.ops.challenge.document_management_service_challenge.adapters.in.web.api.DocumentApi;
import com.clara.ops.challenge.document_management_service_challenge.adapters.in.web.dto.DocumentResponse;
import com.clara.ops.challenge.document_management_service_challenge.adapters.in.web.dto.DownloadResponse;
import com.clara.ops.challenge.document_management_service_challenge.application.dto.SearchDocumentQuery;
import com.clara.ops.challenge.document_management_service_challenge.application.dto.UploadDocumentCommand;
import com.clara.ops.challenge.document_management_service_challenge.application.usecase.DownloadDocumentUseCase;
import com.clara.ops.challenge.document_management_service_challenge.application.usecase.SearchDocumentUseCase;
import com.clara.ops.challenge.document_management_service_challenge.application.usecase.UploadDocumentUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Slf4j
@Validated
@RestController
@RequiredArgsConstructor
@RequestMapping("/documents")
public class DocumentController implements DocumentApi {

  private final UploadDocumentUseCase uploadUseCase;
  private final DownloadDocumentUseCase downloadUseCase;
  private final SearchDocumentUseCase searchUseCase;

  @PostMapping("/upload")
  public ResponseEntity<Void> upload(
      String user,
      String documentName,
      List<String> tags,
      MultipartFile file) throws IOException {

    log.info("starting");

    UploadDocumentCommand command =
        new UploadDocumentCommand(
            user, documentName, tags, file.getInputStream(), file.getSize(), file.getContentType());

    uploadUseCase.execute(command);

    return ResponseEntity.ok().build();
  }

  @GetMapping("{id}/download")
  public ResponseEntity<DownloadResponse> download(@PathVariable String id) {

    String url = downloadUseCase.execute(UUID.fromString(id));

    return ResponseEntity.ok(new DownloadResponse(url));
  }

  @GetMapping("/search")
  public ResponseEntity<Page<DocumentResponse>> search(
      @RequestParam(required = false) String user,
      @RequestParam(required = false) String documentName,
      @RequestParam(required = false) List<String> tags,
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "10") int size) {

    var query = new SearchDocumentQuery(user, documentName, tags, page, size);

    var result = searchUseCase.execute(query);

    return ResponseEntity.ok(result);
  }
}
