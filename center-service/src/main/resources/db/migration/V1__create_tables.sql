CREATE TABLE diving_center (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    city VARCHAR(255) NOT NULL,
    phone VARCHAR(255) NOT NULL
);

CREATE TABLE dive_site (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    max_depth INT NOT NULL,
    difficulty VARCHAR(255) NOT NULL,
    center_id INT NOT NULL,
    FOREIGN KEY (center_id) REFERENCES diving_center(id)
);
