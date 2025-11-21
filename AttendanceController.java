package com.example.attendance.controller;

import com.example.attendance.model.AttendanceRecord;
import com.example.attendance.model.Student;
import com.example.attendance.service.AttendanceService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class AttendanceController {
    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("message", "Attendance System");
        return "index";
    }

    @PostMapping("/students")
    public String addStudent(@RequestParam String rollNumber, @RequestParam String name, Model model) {
        Student s = Student.builder().rollNumber(rollNumber).name(name).build();
        attendanceService.addStudent(s);
        model.addAttribute("success", "Student added");
        return "index";
    }

    @PostMapping("/mark")
    public String mark(@RequestParam String rollNumber, @RequestParam(defaultValue = "true") boolean present, Model model) {
        AttendanceRecord r = attendanceService.markAttendance(rollNumber, present);
        model.addAttribute("success", "Marked attendance for " + r.getStudent().getName());
        return "index";
    }

    @GetMapping("/student/{id}/records")
    public String studentRecords(@PathVariable Long id, Model model) {
        List<AttendanceRecord> list = attendanceService.recordsForStudent(id);
        model.addAttribute("records", list);
        return "records";
    }
}
