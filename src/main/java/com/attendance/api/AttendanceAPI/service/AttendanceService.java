package com.attendance.api.AttendanceAPI.service;

import com.attendance.api.AttendanceAPI.repository.AttendanceRepo;
import com.attendance.api.AttendanceAPI.model.Attendance;
import com.attendance.api.AttendanceAPI.model.Attendance.Status;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.Month;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepo repo;

    public Attendance markAttendance(Attendance att) {
        return repo.save(att);
    }

    public double getPercentage(int rollNo) {
        List<Attendance> list = repo.findByRollNo(rollNo);
        long total = list.size();
        long present = list.stream().filter(a -> a.getStatus() == Status.PRESENT).count();
        return (total == 0) ? 0 : (present * 100.0) / total;
    }

    public Map<String, Object> getMonthlyReport(int rollNo, int month, int year) {
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());

        List<Attendance> list = repo.findByRollNoAndDateBetween(rollNo, start, end);

        long present = list.stream().filter(a -> a.getStatus() == Status.PRESENT).count();
        long absent = list.stream().filter(a -> a.getStatus() == Status.ABSENT).count();
        long late = list.stream().filter(a -> a.getStatus() == Status.LATE).count();

        double percent = getPercentage(rollNo);

        Map<String, Object> map = new LinkedHashMap<>();
        map.put("student", list.isEmpty() ? "N/A" : list.get(0).getStudentName());
        map.put("rollNo", rollNo);

        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("totalDays", list.size());
        summary.put("present", present);
        summary.put("absent", absent);
        summary.put("late", late);
        summary.put("attendancePercentage", String.format("%.2f", percent));

        map.put("month", Month.of(month) + " " + year);
        map.put("summary", summary);

        return map;
    }

    public String getTrend(int rollNo) {
        double thisMonth = getMonthlyPercentage(rollNo, LocalDate.now().getMonthValue(), LocalDate.now().getYear());
        int lastMonthNo = LocalDate.now().minusMonths(1).getMonthValue();
        double lastMonth = getMonthlyPercentage(rollNo, lastMonthNo, LocalDate.now().getYear());

        if (thisMonth > lastMonth) return "improving 📈";
        if (thisMonth < lastMonth) return "declining 📉";
        return "stable ➖";
    }

    private double getMonthlyPercentage(int rollNo, int month, int year) {
        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());
        List<Attendance> list = repo.findByRollNoAndDateBetween(rollNo, start, end);
        long total = list.size();
        long present = list.stream().filter(a -> a.getStatus() == Status.PRESENT).count();
        return (total == 0) ? 0 : (present * 100.0) / total;
    }
}
