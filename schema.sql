-- Run this in your MySQL to create database and a sample student
CREATE DATABASE IF NOT EXISTS attendance_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE attendance_db;

-- tables will be created by Hibernate (spring.jpa.hibernate.ddl-auto=update)
-- insert a sample student (optional)
-- INSERT INTO students (roll_number, name) VALUES ('R001', 'Alice');
