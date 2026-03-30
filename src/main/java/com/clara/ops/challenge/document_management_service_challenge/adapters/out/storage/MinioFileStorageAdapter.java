package com.clara.ops.challenge.document_management_service_challenge.adapters.out.storage;

import com.clara.ops.challenge.document_management_service_challenge.domain.storage.FileStorage;
import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.http.Method;
import java.io.InputStream;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MinioFileStorageAdapter implements FileStorage {

  private final MinioClient minioClient;

  @Value("${minio.bucket}")
  private String bucketName;

  @Override
  public String upload(InputStream inputStream, long size, String path, String contentType) {
    try {
      minioClient.putObject(
          PutObjectArgs.builder().bucket(bucketName).object(path).stream(inputStream, size, -1)
              .contentType(contentType)
              .build());
      return path;
    } catch (Exception e) {
      throw new RuntimeException("Error uploading file", e);
    }
  }

  @Override
  public String generatePresignedUrl(String path) {
    try {
      return minioClient.getPresignedObjectUrl(
          GetPresignedObjectUrlArgs.builder()
              .method(Method.GET)
              .bucket(bucketName)
              .object(path)
              .expiry(60 * 10) // 10 minutes
              .build());
    } catch (Exception e) {
      throw new RuntimeException("Error generating presigned URL", e);
    }
  }
}
