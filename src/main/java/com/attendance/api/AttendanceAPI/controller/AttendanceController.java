package com.attendance.api.AttendanceAPI.controller;

import com.attendance.api.AttendanceAPI.model.Attendance;
import com.attendance.api.AttendanceAPI.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService service;

    @PostMapping("/mark")
    public Attendance mark(@RequestBody Attendance att) {
        return service.markAttendance(att);
    }

    @GetMapping("/{rollNo}/percentage")
    public Map<String, Object> percent(@PathVariable int rollNo) {
        double p = service.getPercentage(rollNo);
        return Map.of("rollNo", rollNo, "attendancePercentage", String.format("%.2f", p));
    }

    @GetMapping("/report/month/{rollNo}")
    public Map<String, Object> month(@PathVariable int rollNo,
                                     @RequestParam int month,
                                     @RequestParam int year) {
        return service.getMonthlyReport(rollNo, month, year);
    }

    @GetMapping("/trends/{rollNo}")
    public Map<String, String> trend(@PathVariable int rollNo) {
        return Map.of("rollNo", String.valueOf(rollNo), "trend", service.getTrend(rollNo));
    }
}
