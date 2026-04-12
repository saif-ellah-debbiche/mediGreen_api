CREATE FUNCTION update_searchable_tsv() RETURNS trigger AS $$
BEGIN
  NEW.searchable_tsv :=
    to_tsvector('simple', NEW.searchable_text);
RETURN NEW;
END
$$ LANGUAGE plpgsql;

CREATE TRIGGER tsvector_update
    BEFORE INSERT OR UPDATE
                         ON plant_embeddings
                         FOR EACH ROW
                         EXECUTE FUNCTION update_searchable_tsv();


CREATE TRIGGER disease_tsvector_update
    BEFORE INSERT OR UPDATE
                         ON disease
                         FOR EACH ROW
                         EXECUTE FUNCTION update_searchable_tsv();

CREATE TRIGGER remedy_tsvector_update
    BEFORE INSERT OR UPDATE
                         ON remedy
                         FOR EACH ROW
                         EXECUTE FUNCTION update_searchable_tsv();