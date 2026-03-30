package com.clara.ops.challenge.document_management_service_challenge.integration;

import io.minio.ListObjectsArgs;
import io.minio.MinioClient;
import io.minio.RemoveObjectArgs;
import io.minio.Result;
import io.minio.messages.Item;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.AfterEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MinIOContainer;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@Testcontainers
@Transactional
@SpringBootTest
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
public abstract class BaseIntegrationTest {

  @Autowired private MinioClient minioClient;

  @Container
  static PostgreSQLContainer<?> postgres =
      new PostgreSQLContainer<>("postgres:15")
          .withDatabaseName("test")
          .withUsername("test")
          .withPassword("test");

  @Container static MinIOContainer minio = new MinIOContainer("minio/minio:latest");

  //      .waitingFor(
  //          Wait.forHttp("/minio/health/ready")
  //              .forStatusCode(200)
  //      );;

  @DynamicPropertySource
  static void registerProps(DynamicPropertyRegistry registry) {
    registry.add("spring.datasource.url", postgres::getJdbcUrl);
    registry.add("spring.datasource.username", postgres::getUsername);
    registry.add("spring.datasource.password", postgres::getPassword);

    registry.add("minio.url", minio::getS3URL);
    registry.add("minio.access-key", minio::getUserName);
    registry.add("minio.secret-key", minio::getPassword);
    registry.add("minio.bucket", () -> "test-bucket");
  }

  @AfterEach
  void clean() throws Exception {

    Iterable<Result<Item>> objects =
        minioClient.listObjects(ListObjectsArgs.builder().bucket("test-bucket").build());

    for (Result<Item> result : objects) {
      Item item = result.get();
      minioClient.removeObject(
          RemoveObjectArgs.builder().bucket("test-bucket").object(item.objectName()).build());
    }
  }
}
