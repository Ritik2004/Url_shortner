CREATE SEQUENCE url_id_seq;

CREATE TABLE urls (
    id BIGINT primary key,
    short_code varchar(16) not null unique,
    long_url varchar(2048) not null,
    created_At TIMESTAMPTZ not null
);