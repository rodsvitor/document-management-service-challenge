package com.clara.ops.challenge.document_management_service_challenge.adapters.in.web.api;

import com.clara.ops.challenge.document_management_service_challenge.adapters.in.web.dto.DocumentResponse;
import com.clara.ops.challenge.document_management_service_challenge.adapters.in.web.dto.DownloadResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Tag(name = "Documents", description = "Document management operations")
public interface DocumentApi {

  @Operation(
      summary = "Upload a document",
      description = "Upload a PDF file with metadata. Supports large files via streaming")
  @ApiResponses({
      @ApiResponse(responseCode = "200", description = "Document uploaded successfully"),
      @ApiResponse(responseCode = "400", description = "Invalid input")
  })
  @PostMapping(value = "/documents/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
  ResponseEntity<Void> upload(
      @Parameter(description = "User identifier", example = "user1")
      @RequestParam String user,

      @Parameter(description = "Document name", example = "contract.pdf")
      @RequestParam String documentName,

      @Parameter(description = "Tags for filtering", example = "[\"finance\",\"2025\"]")
      @RequestParam(required = false) List<String> tags,

      @Parameter(
          description = "PDF file",
          required = true,
          content = @Content(
              mediaType = MediaType.APPLICATION_OCTET_STREAM_VALUE,
              schema = @Schema(type = "string", format = "binary")
          )
      )
      @RequestPart MultipartFile file
  ) throws IOException;


  @Operation(
      summary = "Get download URL",
      description = "Returns a pre-signed URL to download the document")
  @ApiResponse(responseCode = "200", description = "Download URL generated")
  @GetMapping("/documents/{id}/download")
  ResponseEntity<DownloadResponse> download(
      @Parameter(description = "Document ID", example = "uuid")
      @PathVariable String id
  );


  @Operation(
      summary = "Search documents",
      description = "Search documents with optional filters and pagination")
  @ApiResponse(responseCode = "200", description = "Documents retrieved successfully")
  @GetMapping("/documents/search")
  ResponseEntity<Page<DocumentResponse>> search(

      @Parameter(description = "Filter by user")
      @RequestParam(required = false) String user,

      @Parameter(description = "Filter by document name")
      @RequestParam(required = false) String documentName,

      @Parameter(description = "Filter by tags")
      @RequestParam(required = false) List<String> tags,

      @Parameter(description = "Page number", example = "0")
      @RequestParam(defaultValue = "0") int page,

      @Parameter(description = "Page size", example = "10")
      @RequestParam(defaultValue = "10") int size
  );
}
