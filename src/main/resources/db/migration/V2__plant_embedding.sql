CREATE TABLE plant_embeddings (
                                  plant_id BIGINT PRIMARY KEY,
                                  embedding vector(384),
                                  searchable_text TEXT,
                                  searchable_tsv tsvector
);
ALTER TABLE disease
    ADD COLUMN searchable_tsv tsvector;
ALTER TABLE remedy
    ADD COLUMN searchable_tsv tsvector;