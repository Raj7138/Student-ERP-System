package com.ex.sms.controller;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.ex.sms.entity.*;
import com.ex.sms.repository.NotesRepository;
import com.ex.sms.service.*;

@Controller
@RequestMapping("/teacher")
public class TeacherContoller 
{
	@Autowired private StudentService studentService;
	@Autowired private NotesService notesService;
	@Autowired private NotesRepository notesRepository;
	@Autowired private AssignmentService assignmentService;

	@GetMapping("/dashboard")
	public String dashboard(Model model) {
	    model.addAttribute("students", studentService.getAllStudents());
	    model.addAttribute("notes", notesService.getAllNotes());
	    model.addAttribute("assignments", assignmentService.getAllAssignments()); // 👈 important

	    return "teacher/dashboard";
	}
	
	@PostMapping("/upload-notes")
	public String uploadNotes(@RequestParam("file") MultipartFile file,
	                          @RequestParam("description") String description) {
	    try {
	    	String uploadDir = System.getProperty("user.dir") + "/uploads/notes/";


	        File dir = new File(uploadDir);
	        if (!dir.exists()) dir.mkdirs();

	        File dest = new File(uploadDir + file.getOriginalFilename());
	        file.transferTo(dest);

	        Notes note = new Notes();
	        note.setFilename(file.getOriginalFilename());
	        note.setDescription(description);
	        note.setUploadDate(LocalDate.now());
	        notesRepository.save(note);

	        return "redirect:/teacher/dashboard";
	    } catch (IOException e) {
	        e.printStackTrace();
	        return "error";
	    }
	}


	@PostMapping("/update-attendance")
	public String updateAttendance(@RequestParam Long studentId, @RequestParam int attendance)
    {
		Student s = studentService.getStudentById(studentId);
		s.setAttendance(attendance);
		studentService.saveStudent(s);
		
		return "redirect:/teacher/dashboard";
    }
	
	@PostMapping("/login")
	public String login(@RequestParam String emailOrUsername, @RequestParam String password)
    {
		return "redirect:/teacher/dashboard";
    }
	
	
}
