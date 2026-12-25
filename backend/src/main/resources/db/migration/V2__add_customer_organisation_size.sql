ALTER TABLE customers
    ADD COLUMN organisation_size SMALLINT,
    ADD CONSTRAINT chk_customers_organisation_size
        CHECK (organisation_size IN (1, 2, 3));