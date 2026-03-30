package com.clara.ops.challenge.document_management_service_challenge.domain.model;

import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class DocumentTag {

  private UUID id;
  private String tag;
  private Document document;
}
