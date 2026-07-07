package com.spring_mvc.service;

import java.util.List;

import com.spring_mvc.entity.Student;

public interface StudentService {

	public void createStudent(Student std);

	public List<Student> getAllStudents();

	public void updateStudent(Student std);

}
