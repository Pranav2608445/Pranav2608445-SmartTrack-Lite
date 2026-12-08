CREATE DATABASE IF NOT EXISTS smarttrack_lite;
USE smarttrack_lite;

CREATE TABLE IF NOT EXISTS users (
  user_id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  password VARCHAR(100) NOT NULL,
  role ENUM('STUDENT','RECRUITER','ADMIN') NOT NULL DEFAULT 'STUDENT',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS students (
  student_id INT PRIMARY KEY AUTO_INCREMENT,
  user_id INT NOT NULL UNIQUE,
  branch VARCHAR(100) NOT NULL,
  cgpa DECIMAL(3,2) NOT NULL,
  skills VARCHAR(500),
  CONSTRAINT fk_student_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS jobs (
  job_id INT PRIMARY KEY AUTO_INCREMENT,
  recruiter_id INT NOT NULL,
  company_name VARCHAR(150) NOT NULL,
  job_title VARCHAR(150) NOT NULL,
  description TEXT,
  min_cgpa DECIMAL(3,2) DEFAULT 0,
  branch VARCHAR(100) DEFAULT 'ALL',
  deadline DATE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_job_recruiter FOREIGN KEY (recruiter_id) REFERENCES users(user_id)
);

CREATE TABLE IF NOT EXISTS applications (
  application_id INT PRIMARY KEY AUTO_INCREMENT,
  student_id INT NOT NULL,
  job_id INT NOT NULL,
  application_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  status ENUM('PENDING','SHORTLISTED','REJECTED','SELECTED') DEFAULT 'PENDING',
  UNIQUE KEY unique_student_job (student_id, job_id),
  CONSTRAINT fk_application_student FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
  CONSTRAINT fk_application_job FOREIGN KEY (job_id) REFERENCES jobs(job_id) ON DELETE CASCADE
);

-- Create the first admin account through registration, then change its role:
-- UPDATE users SET role='ADMIN' WHERE email='your-admin-email@example.com';