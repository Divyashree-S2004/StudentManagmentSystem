package com.spring.layers.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.spring.layers.service.StudentService;

@Component
public class StudentController {
	@Autowired
	private StudentService ss;
          public  void createStudent(){
        	  
        	  ss.addStudent();
		
        	  
          }
          
          public void findStudent() {
        	  ss.fetchStudentById();
          }
          
          public void updateStudent() {
        	  ss.updateStudentMarks();
          }
          public void deleteStudent() {
        	  ss.removeStudent();
          }
}