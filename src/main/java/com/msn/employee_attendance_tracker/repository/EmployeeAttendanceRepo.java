package com.msn.employee_attendance_tracker.repository;

import com.msn.employee_attendance_tracker.entity.AttendanceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeAttendanceRepo extends JpaRepository<AttendanceEntity,Long> {
}
