package com.spring_mvc.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import com.spring_mvc.entity.Student;
import com.spring_mvc.service.StudentService;

@Controller
public class StudentController {
	
//	@GetMapping("/student/{stdId}")
//	public String getStudentById(@PathVariable int stdId, Model model)
//	{
//		
//		System.out.println(">>>> Get all students request received...");
//		
//		// go to DB then find student by Id
//		
//		Student s = new Student();
//		
//		s.setId(10);
//		s.setName("Ram");
//		s.setAddress("pune");
//		
//		model.addAttribute("std", s);
//		
//		return "renderStudent";
//		
//	}
	
	@Autowired
	StudentService studentService;
	
	@PostMapping("/student")
	public String CreateStudent(HttpServletRequest httpRequest,  HttpServletResponse httpResponse,Model model) {
		
		System.out.println(">>>> Create student request received...");
		
		Student s = new Student();
		s.setName(httpRequest.getParameter("name"));
		s.setAddress(httpRequest.getParameter("address"));
		System.out.println(">>>> Student Details: "+s);
		// call service layer to save student
		studentService.createStudent(s);
		model.addAttribute("std", s);
		
		return "renderStudent";
	}
	
	@GetMapping("/getAllStudents")
	public String getAllStudents(Model model) {
		System.out.println(">>>> Get all students request received...");
		// call service layer to get all students
		List<Student> studentList = studentService.getAllStudents();
		model.addAttribute("studentList", studentList);
		
		return "renderStudents";
	}
	
	@PostMapping("/updateStudent")
	public String updateStudent(HttpServletRequest httpRequest, HttpServletResponse httpResponse, Model model) {

		System.out.println(">>>> Update student request received...");

		Student s = new Student();
		s.setId(Integer.parseInt(httpRequest.getParameter("id")));
		s.setName(httpRequest.getParameter("name"));
		s.setAddress(httpRequest.getParameter("address"));
		
		// call service layer to update student
		studentService.updateStudent(s);
		model.addAttribute("std", s);

		return "renderStudent";
	}
	
	
	
	
	

}
