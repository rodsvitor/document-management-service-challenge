package com.clara.ops.challenge.document_management_service_challenge.integration;

import static org.assertj.core.api.Assertions.fail;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.concurrent.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

@AutoConfigureMockMvc
class UploadConcurrencyTest extends BaseIntegrationTest {

  @Autowired private MockMvc mockMvc;

  @Test
  void shouldHandleConcurrentUploads() throws InterruptedException {

    int threads = 10;
    CountDownLatch latch;
    try (ExecutorService executor = Executors.newFixedThreadPool(threads)) {
      latch = new CountDownLatch(threads);

      for (int i = 0; i < threads; i++) {
        int index = i;

        executor.submit(
            () -> {
              try {
                MockMultipartFile file =
                    new MockMultipartFile(
                        "file", "file" + index + ".pdf", "application/pdf", "data".getBytes());

                mockMvc
                    .perform(
                        multipart("/documents/upload")
                            .file(file)
                            .param("user", "user" + index)
                            .param("documentName", "doc" + index)
                            .param("tags", "tag"))
                    .andExpect(status().isOk());

              } catch (Exception e) {
                fail(e.getMessage());
              } finally {
                latch.countDown();
              }
            });
      }
    }

    latch.await();
  }
}
