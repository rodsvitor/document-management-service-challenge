package com.clara.ops.challenge.document_management_service_challenge.domain.storage;

import java.io.InputStream;

public interface FileStorage {

  String upload(InputStream inputStream, long size, String path, String contentType);

  String generatePresignedUrl(String path);
}
