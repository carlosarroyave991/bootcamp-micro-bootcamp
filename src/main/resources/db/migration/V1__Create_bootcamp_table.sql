CREATE TABLE bootcamp (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    release_date DATE,
    course_duration VARCHAR(100)
);