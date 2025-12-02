package com.attendance.api.AttendanceAPI.repository;

import com.attendance.api.AttendanceAPI.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface AttendanceRepo extends JpaRepository<Attendance, Integer> {
    List<Attendance> findByRollNo(int rollNo);
    List<Attendance> findByRollNoAndDateBetween(int rollNo, LocalDate start, LocalDate end);
}
