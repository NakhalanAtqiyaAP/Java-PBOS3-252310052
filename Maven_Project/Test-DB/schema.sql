DROP TABLE IF EXISTS aset_test;
DROP TYPE IF EXISTS spec_singkat;

CREATE TYPE spec_singkat AS (
    merk VARCHAR(50),
    tahun_beli INT
);

CREATE TABLE aset_test (
    id_aset SERIAL PRIMARY KEY,
    nama_aset VARCHAR(100) NOT NULL,
    spesifikasi spec_singkat NOT NULL
);

INSERT INTO aset_test (nama_aset, spesifikasi)
VALUES ('Monitor Dell 24 Inch', ROW('Dell', 2025));