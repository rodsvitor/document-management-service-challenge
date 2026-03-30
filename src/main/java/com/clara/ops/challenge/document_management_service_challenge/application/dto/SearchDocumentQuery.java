package com.clara.ops.challenge.document_management_service_challenge.application.dto;

import java.util.List;

public record SearchDocumentQuery(
    String user, String documentName, List<String> tags, int page, int size) {}
