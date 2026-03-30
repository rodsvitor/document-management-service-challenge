package com.clara.ops.challenge.document_management_service_challenge.application.dto;

import java.io.InputStream;
import java.util.List;

public record UploadDocumentCommand(
    String user,
    String documentName,
    List<String> tags,
    InputStream inputStream,
    long size,
    String contentType) {}
