package com.example.attendance.service;

import com.example.attendance.model.AttendanceRecord;
import com.example.attendance.model.Student;
import com.example.attendance.repository.AttendanceRecordRepository;
import com.example.attendance.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AttendanceService {
    private final StudentRepository studentRepository;
    private final AttendanceRecordRepository attendanceRecordRepository;

    public AttendanceService(StudentRepository studentRepository, AttendanceRecordRepository attendanceRecordRepository) {
        this.studentRepository = studentRepository;
        this.attendanceRecordRepository = attendanceRecordRepository;
    }

    public Student addStudent(Student s) {
        return studentRepository.save(s);
    }

    public AttendanceRecord markAttendance(String rollNumber, boolean present) {
        Student student = studentRepository.findByRollNumber(rollNumber)
                .orElseThrow(() -> new RuntimeException("Student not found: " + rollNumber));
        AttendanceRecord rec = AttendanceRecord.builder()
                .student(student)
                .present(present)
                .attendedOn(LocalDateTime.now())
                .build();
        return attendanceRecordRepository.save(rec);
    }

    public List<AttendanceRecord> recordsForStudent(Long studentId) {
        Student s = studentRepository.findById(studentId).orElseThrow();
        return attendanceRecordRepository.findByStudent(s);
    }
}
