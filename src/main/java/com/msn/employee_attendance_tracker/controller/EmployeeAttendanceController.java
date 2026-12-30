package com.msn.employee_attendance_tracker.controller;

import com.msn.employee_attendance_tracker.entity.AttendanceEntity;
import com.msn.employee_attendance_tracker.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
// Base : http://localhost:8431/attendance
@RequestMapping("/attendance")
public class EmployeeAttendanceController {

    @Autowired
    AttendanceService attendanceService;

    // POST : http://localhost:8431/attendance
    @PostMapping
    AttendanceEntity markAttendance(@RequestBody AttendanceEntity attendanceEntity) {
        return attendanceService.markAttendance(attendanceEntity);
    }

    // GET : http://localhost:8431/attendance
    @GetMapping
    List<AttendanceEntity> getAllAttendanceRecords() {
        return attendanceService.getAllAttendanceRecords();
    }

    // GET : http://localhost:8431/attendance/getAttendanceById/{id}
    @GetMapping("/getAttendanceById/{id}")
    AttendanceEntity getAttendanceById(@PathVariable("id") Long attendanceId) {
        return attendanceService.getAttendanceById(attendanceId);
    }

    // PUT : http://localhost:8431/attendance/updateAttendanceById/{id}
    @PutMapping("/updateAttendanceById/{id}")
    AttendanceEntity updateAttendanceById(@PathVariable("id") Long attendanceId, @RequestBody AttendanceEntity attendanceEntity) {
        return attendanceService.updateAttendanceById(attendanceEntity, attendanceId);
    }

    // DELETE : http://localhost:8431/attendance/deleteAttendanceById/{id}
    @DeleteMapping("/deleteAttendanceById/{id}")
    String deleteAttendanceById(@PathVariable("id") Long attendanceId) {
        attendanceService.deleteAttendanceById(attendanceId);
        return "Employee Attendance with Id " + attendanceId + " has Deleted";
    }
}
