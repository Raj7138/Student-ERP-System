package com.ex.sms.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ex.sms.entity.*;
import com.ex.sms.service.StudentService;
import com.ex.sms.repository.*;

@Service 
public class StudentServiceImpl implements StudentService
{
	@Autowired
	private StudentRepository studentRepository;
	
	@Override
	public Student saveStudent(Student student)
	{
		return studentRepository.save(student);
	}
	
	@Override
	public Student getStudentById(Long id)
	{
		return studentRepository.findById(id).orElse(null);
	}
	
	@Override
	public List<Student> getAllStudents()
	{
		return studentRepository.findAll();
	}
	
	@Override
	public Student login(String email, String password)
	{
		Student s = studentRepository.findByEmail(email);
		
		return (s != null && s.getPassword().equals(password)) ? s : null;
	}
}
