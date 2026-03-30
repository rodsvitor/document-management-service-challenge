package com.clara.ops.challenge.document_management_service_challenge.adapters.out.persistence.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "document")
public class DocumentEntity {

  @Id private UUID id;

  @Column(name = "user_name", nullable = false)
  private String user;

  @Column(nullable = false)
  private String documentName;

  @Column(nullable = false)
  private String minioPath;

  @Column(nullable = false)
  private long fileSize;

  @Column(nullable = false)
  private String fileType;

  @Column(nullable = false)
  private Instant createdAt;

  @OneToMany(mappedBy = "document", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<DocumentTagEntity> tags;
}
