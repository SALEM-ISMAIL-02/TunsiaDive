CREATE TABLE dive_session (
    id INT AUTO_INCREMENT PRIMARY KEY,
    center_id INT NOT NULL,
    site_id INT NOT NULL,
    date_time DATETIME(6) NOT NULL,
    capacity INT NOT NULL,
    reserved_places INT NOT NULL,
    required_certification VARCHAR(255) NOT NULL,
    status VARCHAR(255) NOT NULL
);

CREATE TABLE passenger (
    id INT AUTO_INCREMENT PRIMARY KEY,
    booking_id INT NOT NULL UNIQUE,
    diver_id INT NOT NULL,
    full_name VARCHAR(255) NOT NULL,
    certification VARCHAR(255) NOT NULL,
    session_id INT NOT NULL,
    FOREIGN KEY (session_id) REFERENCES dive_session(id)
);
