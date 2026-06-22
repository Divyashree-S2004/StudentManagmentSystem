package com.spring.layers;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.spring.layers.config.AppConfig;
import com.spring.layers.controller.StudentController;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext ac = new AnnotationConfigApplicationContext(AppConfig.class);
        StudentController sc=ac.getBean(StudentController.class);
        sc.createStudent();
        //sc.findStudent();
        //sc.updateStudent();
        //sc.deleteStudent();
    }
}