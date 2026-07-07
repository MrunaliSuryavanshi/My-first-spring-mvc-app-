package com.spring_mvc.dao;

import java.util.List;

import com.spring_mvc.entity.Student;

public interface StudentDao {
	
	public void saveStudent(Student std);
	
	public List<Student> getAllStudents();
	
	public void updateStudent(Student std);

}
