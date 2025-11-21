package com.example.attendance.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "attendance_records",
       uniqueConstraints = {@UniqueConstraint(columnNames = {"student_id", "attended_on"})})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "student_id")
    private Student student;

    @Column(name = "attended_on", nullable = false)
    private LocalDateTime attendedOn;

    @Column(nullable = false)
    private boolean present;
}
