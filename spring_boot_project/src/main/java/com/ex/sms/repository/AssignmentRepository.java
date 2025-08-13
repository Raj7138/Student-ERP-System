package com.ex.sms.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ex.sms.entity.Assignment;

public interface AssignmentRepository extends JpaRepository<Assignment, Long>
{
	List<Assignment> findByStudentId(Long studentId);
}
