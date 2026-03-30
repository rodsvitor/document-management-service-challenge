package com.clara.ops.challenge.document_management_service_challenge.adapters.out.persistence.repository;

import com.clara.ops.challenge.document_management_service_challenge.adapters.out.persistence.entity.DocumentEntity;
import com.clara.ops.challenge.document_management_service_challenge.adapters.out.persistence.entity.DocumentTagEntity;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.CollectionUtils;

public class DocumentSpecification {

  public static Specification<DocumentEntity> withFilters(
      String user, String documentName, List<String> tags) {

    return (root, query, cb) -> {
      query.distinct(true);

      var predicate = cb.conjunction();

      if (user != null) {
        predicate = cb.and(predicate, cb.equal(root.get("user"), user));
      }

      if (documentName != null) {
        predicate =
            cb.and(
                predicate,
                cb.like(
                    cb.lower(root.get("documentName")), "%" + documentName.toLowerCase() + "%"));
      }

      if (!CollectionUtils.isEmpty(tags)) {
        Join<DocumentEntity, DocumentTagEntity> tagJoin = root.join("tags", JoinType.INNER);

        predicate = cb.and(predicate, tagJoin.get("tag").in(tags));
      }

      return predicate;
    };
  }
}
