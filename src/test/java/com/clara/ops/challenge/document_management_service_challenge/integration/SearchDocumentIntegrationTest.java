package com.clara.ops.challenge.document_management_service_challenge.integration;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.minio.MinioClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

@AutoConfigureMockMvc
class SearchDocumentIntegrationTest extends BaseIntegrationTest {

  @Autowired private MockMvc mockMvc;

  @Autowired private ObjectMapper objectMapper;

  @Autowired private MinioClient minioClient;

  private void upload(String user, String name, String tag) throws Exception {
    MockMultipartFile file =
        new MockMultipartFile("file", name, "application/pdf", "data".getBytes());

    mockMvc
        .perform(
            multipart("/documents/upload")
                .file(file)
                .param("user", user)
                .param("documentName", name)
                .param("tags", tag))
        .andExpect(status().isOk());
  }

  @Test
  void shouldFilterByUser() throws Exception {

    upload("user1", "doc1.pdf", "tag1");
    upload("user2", "doc2.pdf", "tag2");

    mockMvc
        .perform(get("/documents/search").param("user", "user1"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.content.length()").value(1));
  }

  @Test
  void shouldFilterByDocumentName() throws Exception {

    upload("user1", "invoice.pdf", "tag1");
    upload("user1", "report.pdf", "tag1");

    mockMvc
        .perform(get("/documents/search").param("documentName", "invoice.pdf"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.content.length()").value(1));
  }

  @Test
  void shouldFilterByTags() throws Exception {

    upload("user1", "doc1.pdf", "finance");
    upload("user1", "doc2.pdf", "tech");

    mockMvc
        .perform(get("/documents/search").param("tags", "finance"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.content.length()").value(1));
  }

  @Test
  void shouldPaginateResults() throws Exception {

    for (int i = 0; i < 15; i++) {
      upload("user", "doc" + i + ".pdf", "tag");
    }

    mockMvc
        .perform(get("/documents/search").param("page", "0").param("size", "10"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.content.length()").value(10));
  }
}
