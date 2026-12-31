CREATE DATABASE IF NOT EXISTS placement_db;

USE placement_db;

CREATE TABLE IF NOT EXISTS candidates (
    candidate_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(70) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    qualification VARCHAR(70) NOT NULL,
    cgpa DECIMAL(4,2) NOT NULL,
    backlogs INT NOT NULL,
    CONSTRAINT chk_candidate_cgpa CHECK (cgpa BETWEEN 0 AND 10),
    CONSTRAINT chk_candidate_backlogs CHECK (backlogs >= 0)
);

CREATE TABLE IF NOT EXISTS drives (
    drive_id INT AUTO_INCREMENT PRIMARY KEY,
    company_name VARCHAR(100) NOT NULL,
    `role` VARCHAR(80) NOT NULL,
    min_cgpa DECIMAL(4,2) NOT NULL,
    max_backlogs INT NOT NULL,
    CONSTRAINT chk_drive_cgpa CHECK (min_cgpa BETWEEN 0 AND 10),
    CONSTRAINT chk_drive_backlogs CHECK (max_backlogs >= 0)
);

CREATE TABLE IF NOT EXISTS applications (
    application_id INT AUTO_INCREMENT PRIMARY KEY,
    candidate_id INT NOT NULL,
    drive_id INT NOT NULL,
    status VARCHAR(20) NOT NULL,
    applied_date DATE NOT NULL,

    CONSTRAINT fk_app_candidate
        FOREIGN KEY (candidate_id)
        REFERENCES candidates(candidate_id)
        ON DELETE RESTRICT,

    CONSTRAINT fk_app_drive
        FOREIGN KEY (drive_id)
        REFERENCES drives(drive_id)
        ON DELETE RESTRICT,

    CONSTRAINT uq_candidate_drive
        UNIQUE (candidate_id, drive_id),

    CONSTRAINT chk_app_status
        CHECK (status IN ('APPLIED', 'SHORTLISTED',
                          'SELECTED', 'REJECTED'))
);