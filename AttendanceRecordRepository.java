package com.example.attendance.repository;

import com.example.attendance.model.AttendanceRecord;
import com.example.attendance.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AttendanceRecordRepository extends JpaRepository<AttendanceRecord, Long> {
    List<AttendanceRecord> findByStudent(Student student);
    List<AttendanceRecord> findByAttendedOnBetween(LocalDateTime start, LocalDateTime end);
}
