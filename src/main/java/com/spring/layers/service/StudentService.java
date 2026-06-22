package com.spring.layers.service;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.spring.layers.model.Student;
import com.spring.layers.repository.StudentRepository;

@Component
public class StudentService {
	Scanner scan = new Scanner(System.in);
	@Autowired
	StudentRepository repository;
	public void addStudent() {
		Student s = new Student();
		System.out.println("enter student details");
		
		System.out.println("enter the Id");
		s.setId(scan.nextInt());
		
		System.out.println("enter the Name");
		s.setName(scan.next());
		
		System.out.println("enter the Marks");
		s.setMarks(scan.nextInt());
		
		repository.SaveStudent(s);
		System.out.println("saved successfully");
		
	}
	
	public void fetchStudentById() {
		
		System.out.println("enter the Id");
		int studentId = scan.nextInt();
		
		Student existingStudent = repository.findStudentById(studentId);
		
		if(existingStudent != null) {
			System.out.println("Student details:");
			System.out.println("Id:"+existingStudent.getId());
			System.out.println("Name:"+existingStudent.getName());
			System.out.println("Marks:"+existingStudent.getMarks());
		}
		else {
			System.err.println("\n Student Not Found");
		}
		
	}
	public void updateStudentMarks() {
		System.out.println("enter the Id");
		Student existingStudent = repository.findStudentById(scan.nextInt());
		
		if(existingStudent != null) {
			System.out.println("Enter Updated Marks");
			existingStudent.setMarks(scan.nextInt());
			
			repository.updateStudentMarksById(existingStudent);
			System.out.println("Student marks updated successfully");
		}
		else {
			System.err.println("Student Not Found");
		}
	}
	
	public void removeStudent() {
	    System.out.println("Enter Student Id");

	    int id = scan.nextInt();

	    Student existingStudent = repository.findStudentById(id);

	    if(existingStudent != null) {
	        repository.deleteStudent(id);
	        System.out.println("student details deleted successfully");
	    }
	    else {
	        System.out.println("Student not found");
	    }
	}
	
	}