CREATE INDEX idx_plant_search_trgm
    ON plant_embeddings
    USING GIN (searchable_text gin_trgm_ops);

CREATE INDEX disease_trgm_idx
    ON disease USING GIN (searchable_text gin_trgm_ops);

CREATE INDEX remedy_trgm_idx
    ON remedy USING GIN (searchable_text gin_trgm_ops);