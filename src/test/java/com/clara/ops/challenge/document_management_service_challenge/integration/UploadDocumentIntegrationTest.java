package com.clara.ops.challenge.document_management_service_challenge.integration;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

@AutoConfigureMockMvc
class UploadDocumentIntegrationTest extends BaseIntegrationTest {

  @Autowired private MockMvc mockMvc;

  @Test
  void shouldUploadDocumentSuccessfully() throws Exception {

    MockMultipartFile file =
        new MockMultipartFile(
            "file",
            "test.pdf",
            "application/pdf",
            new ClassPathResource("test.pdf").getInputStream());

    mockMvc
        .perform(
            multipart("/documents/upload")
                .file(file)
                .param("user", "user1")
                .param("documentName", "test.pdf")
                .param("tags", "tag1"))
        .andExpect(status().isOk());
  }
}
