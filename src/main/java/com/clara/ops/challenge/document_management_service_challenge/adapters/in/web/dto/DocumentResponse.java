package com.clara.ops.challenge.document_management_service_challenge.adapters.in.web.dto;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record DocumentResponse(
    UUID id,
    String user,
    String documentName,
    List<String> tags,
    long fileSize,
    String fileType,
    Instant createdAt) {}
