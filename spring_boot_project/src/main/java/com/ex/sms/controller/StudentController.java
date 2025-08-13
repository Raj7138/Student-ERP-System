package com.ex.sms.controller;

import com.ex.sms.entity.*;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.ex.sms.service.*;

@Controller
@RequestMapping("/student") 
public class StudentController 
{
	@Autowired private StudentService studentService;
	@Autowired private NotesService notesService;
	@Autowired private AssignmentService assignmentService;
	
	@PostMapping("/login")
	public String login(@RequestParam String emailOrUsername, @RequestParam String password, Model model)
    {
	   	 Student s = studentService.login(emailOrUsername,password);
	   	 if(s != null)
	   	 {
	   		 return "redirect:/student/dashboard/" + s.getId();
	   	 }
   		 model.addAttribute("error","Invalid Login");
   		 return "login";
    }

	@GetMapping("/dashboard/{id}")
	public String dashboard(@PathVariable Long id, Model model) {
	    model.addAttribute("student", studentService.getStudentById(id));
	    model.addAttribute("notes", notesService.getAllNotes());
	    model.addAttribute("assignments", assignmentService.getAssignmentsByStudentId(id)); // ✅
	    return "student/dashboard";
	}

	
	@PostMapping("/submit-assignment")
	public String submitAssignment(@RequestParam Long studentId,
	                               @RequestParam("file") MultipartFile file) throws IOException {

	    // Save to static folder
		String uploadDir = System.getProperty("user.dir") + "/uploads/assignments/";
	    File dir = new File(uploadDir);
	    if (!dir.exists()) dir.mkdirs();

	    // Full file path
	    File savedFile = new File(uploadDir + File.separator + file.getOriginalFilename());
	    file.transferTo(savedFile);

	    // Save to DB
	    Assignment a = new Assignment();
	    a.setFileName(file.getOriginalFilename());
	    a.setUploadDate(LocalDate.now());
	    a.setStudent(studentService.getStudentById(studentId));
	    assignmentService.saveAssignment(a);

	    return "redirect:/student/dashboard/" + studentId;
	}

}
