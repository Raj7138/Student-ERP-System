package com.ex.sms.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ex.sms.entity.*;
import com.ex.sms.service.*;
import com.ex.sms.repository.*;

@Service
public class TeacherServiceImpl implements TeacherService
{
	@Autowired
	private TeacherRepository teacherRepository;
	
	@Override
	public Teacher login(String username, String password)
	{
		Teacher teacher = teacherRepository.findByUsername(username);
		
		return (teacher != null && teacher.getPassword().equals(password)) ? teacher : null;
	}
}
