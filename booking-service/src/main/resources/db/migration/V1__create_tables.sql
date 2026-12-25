CREATE TABLE diver (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    certification VARCHAR(255) NOT NULL
);

CREATE TABLE booking (
    id INT AUTO_INCREMENT PRIMARY KEY,
    diver_id INT NOT NULL,
    session_id INT NOT NULL,
    status VARCHAR(255) NOT NULL,
    created_at DATETIME(6) NOT NULL,
    FOREIGN KEY (diver_id) REFERENCES diver(id),
    UNIQUE (diver_id, session_id)
);
