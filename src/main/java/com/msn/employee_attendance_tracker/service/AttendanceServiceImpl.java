package com.msn.employee_attendance_tracker.service;

import com.msn.employee_attendance_tracker.entity.AttendanceEntity;
import com.msn.employee_attendance_tracker.repository.EmployeeAttendanceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceServiceImpl implements AttendanceService{
    @Autowired
    EmployeeAttendanceRepo attendanceRepo;
    @Override
    public AttendanceEntity markAttendance(AttendanceEntity attendanceEntity) {
        return attendanceRepo.save(attendanceEntity);
    }

    @Override
    public List<AttendanceEntity> getAllAttendanceRecords() {
        return attendanceRepo.findAll();
    }

    @Override
    public AttendanceEntity getAttendanceById(Long attendanceId) {
        return attendanceRepo.findById(attendanceId).get();
    }

    @Override
    public AttendanceEntity updateAttendanceById(AttendanceEntity attendanceEntity, Long attendanceId) {
        AttendanceEntity existingAttendance = getAttendanceById(attendanceId);
        existingAttendance.setEmployeeCode(attendanceEntity.getEmployeeCode());
        existingAttendance.setEmployeeName(attendanceEntity.getEmployeeName());
        existingAttendance.setAttendanceDate(attendanceEntity.getAttendanceDate());
        existingAttendance.setCheckInTime(attendanceEntity.getCheckInTime());
        existingAttendance.setCheckOutTime(attendanceEntity.getCheckOutTime());
        existingAttendance.setWorkingHours(attendanceEntity.getWorkingHours());
        existingAttendance.setAttendanceType(attendanceEntity.getAttendanceType());
        existingAttendance.setAttendanceStatus(attendanceEntity.getAttendanceStatus());
        return attendanceRepo.save(existingAttendance);
    }

    @Override
    public void deleteAttendanceById(Long attendanceId) {
        attendanceRepo.deleteById(attendanceId);

    }
}
