package com.ex.sms.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ex.sms.entity.*;
import com.ex.sms.service.AssignmentService;
import com.ex.sms.repository.*;

@Service
public class AssignmentServiceImpl implements AssignmentService
{
	@Autowired
	private AssignmentRepository assignmentRepository;
	
	@Override
	public Assignment saveAssignment(Assignment assignment)
	{
		return assignmentRepository.save(assignment);
	}
	
	@Override
	public List<Assignment> getAssignmentsByStudentId(Long studentId)
	{
		return assignmentRepository.findByStudentId(studentId);
	}
	
	@Override
    public List<Assignment> getAllAssignments() {
        return assignmentRepository.findAll(); // ✅ Teacher will use this
    }
}
