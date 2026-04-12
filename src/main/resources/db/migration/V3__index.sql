CREATE INDEX idx_search_tsv
    ON plant_embeddings
    USING GIN (searchable_tsv);
CREATE INDEX disease_search_idx
    ON disease
    USING GIN (searchable_tsv);
CREATE INDEX remedy_search_idx
    ON remedy
    USING GIN (searchable_tsv);