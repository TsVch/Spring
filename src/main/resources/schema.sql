CREATE TABLE messages (
    id IDENTITY PRIMARY KEY,
    body VARCHAR(255)
);

CREATE TABLE headers (
    id IDENTITY PRIMARY KEY,
    message_id BIGINT,
    header_key VARCHAR(100),
    header_value VARCHAR(255),
    FOREIGN KEY (message_id) REFERENCES messages(id)
);