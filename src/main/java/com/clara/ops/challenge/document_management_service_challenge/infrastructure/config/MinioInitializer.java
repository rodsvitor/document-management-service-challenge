package com.clara.ops.challenge.document_management_service_challenge.infrastructure.config;

import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MinioInitializer {

  private final MinioClient client;

  @Value("${minio.bucket}")
  private String bucketName;

  @PostConstruct
  public void init() {
    try {
      boolean exists = client.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());

      if (!exists) {
        client.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
      }

    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }
}
