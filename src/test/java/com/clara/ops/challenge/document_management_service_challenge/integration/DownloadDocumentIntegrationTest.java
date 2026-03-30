package com.clara.ops.challenge.document_management_service_challenge.integration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

@AutoConfigureMockMvc
class DownloadDocumentIntegrationTest extends BaseIntegrationTest {

  @Autowired private MockMvc mockMvc;

  @Autowired private ObjectMapper objectMapper;

  @Test
  void shouldReturnPresignedUrl() throws Exception {

    // 1. Upload document
    MockMultipartFile file =
        new MockMultipartFile("file", "doc.pdf", "application/pdf", "data".getBytes());

    String uploadResponse =
        mockMvc
            .perform(
                multipart("/documents/upload")
                    .file(file)
                    .param("user", "user1")
                    .param("documentName", "doc.pdf")
                    .param("tags", "tag"))
            .andReturn()
            .getResponse()
            .getContentAsString();

    String searchResponse =
        mockMvc.perform(get("/documents/search")).andReturn().getResponse().getContentAsString();

    JsonNode root = objectMapper.readTree(searchResponse);
    String id = root.get("content").get(0).get("id").asText();

    // 2. Call download
    String response =
        mockMvc
            .perform(get("/documents/" + id + "/download"))
            .andReturn()
            .getResponse()
            .getContentAsString();

    JsonNode json = objectMapper.readTree(response);
    String url = json.get("url").asText();

    // 3. Validate URL
    assertThat(url).contains("http");
    assertThat(url).contains("X-Amz"); // MinIO/S3 signature pattern
  }
}
