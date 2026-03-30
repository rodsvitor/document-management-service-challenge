package com.clara.ops.challenge.document_management_service_challenge.domain.model;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record Document(
    UUID id,
    String user,
    String documentName,
    List<String> tags,
    String minioPath,
    long fileSize,
    String fileType,
    Instant createdAt) {

  public static Document of(
      String user,
      String documentName,
      List<String> tags,
      String minioPath,
      long fileSize,
      String fileType) {

    return new Document(
        UUID.randomUUID(), user, documentName, tags, minioPath, fileSize, fileType, Instant.now());
  }
}
