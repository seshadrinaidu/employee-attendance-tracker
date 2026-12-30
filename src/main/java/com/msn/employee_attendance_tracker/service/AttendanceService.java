package com.msn.employee_attendance_tracker.service;

import com.msn.employee_attendance_tracker.entity.AttendanceEntity;

import java.util.List;

public interface AttendanceService {
    // Create / log a new attendance record
    AttendanceEntity markAttendance(AttendanceEntity attendanceEntity);

    // Get all attendance records
    List<AttendanceEntity> getAllAttendanceRecords();

    // Get a single attendance record by attendanceId
    AttendanceEntity getAttendanceById(Long attendanceId);

    // Update attendance record by attendanceId
    AttendanceEntity updateAttendanceById(AttendanceEntity attendanceEntity, Long attendanceId);

    // Delete an attendance record by attendanceId
    void deleteAttendanceById(Long attendanceId);
}
