--The script to initialize the schema was sourced from the Spring Batch Core dependency: org.springframework.batch.core.

CREATE TABLE document (
    id            UUID PRIMARY KEY,
    user_name     VARCHAR(255) NOT NULL,
    document_name VARCHAR(255) NOT NULL,
    minio_path    VARCHAR(500) NOT NULL,
    file_size     BIGINT       NOT NULL,
    file_type     VARCHAR(100) NOT NULL,
    created_at    TIMESTAMP    NOT NULL
);

CREATE TABLE document_tag
(
    id          UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    document_id UUID         NOT NULL,
    tag         VARCHAR(100) NOT NULL,

    CONSTRAINT fk_document
        FOREIGN KEY (document_id)
            REFERENCES document (id)
            ON DELETE CASCADE
);

CREATE INDEX idx_document_user ON document(user_name);
CREATE INDEX idx_document_name ON document(document_name);
CREATE INDEX idx_document_created_at ON document(created_at DESC);
CREATE INDEX idx_tag ON document_tag(tag);