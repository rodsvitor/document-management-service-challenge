package com.clara.ops.challenge.document_management_service_challenge.adapters.out.persistence.entity;

import jakarta.persistence.*;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "document_tag")
public class DocumentTagEntity {

  @Id @GeneratedValue private UUID id;

  @Column(name = "tag", nullable = false)
  private String tag;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "document_id", nullable = false)
  private DocumentEntity document;
}
