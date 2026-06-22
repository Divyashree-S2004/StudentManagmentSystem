package com.spring.layers.repository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Component;

import com.spring.layers.model.Student;
@Component
public class StudentRepository {
	
	public SessionFactory getFactory() {
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Student.class);
		
		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();
		return sf;
		
	}
	
	public void SaveStudent(Student student){
		
		SessionFactory sf = getFactory();
		Session session = sf.openSession();
		Transaction tran = session.getTransaction();
		tran.begin();
		
		session.save(student);
		
		tran.commit();
		session.close();
		sf.close();
		
		
	}
	public Student findStudentById(int id) {
		SessionFactory sf = getFactory();
		Session session = sf.openSession();
		Student existingStudent = session.get(Student.class, id);
		
		session.close();
		sf.close();
		
		return existingStudent;
	}
	public void updateStudentMarksById(Student student) {
		
		SessionFactory sf = getFactory();
		Session session = sf.openSession();
		Transaction tran = session.getTransaction();
		tran.begin();
		
		session.update(student);
		
		tran.commit();
		session.close();
		sf.close();
	}
	public void deleteStudent(int id) {
		SessionFactory sf = getFactory();
		Session session = sf.openSession();
		
		Student existingStudent = session.get(Student.class, id);
		
		Transaction tran = session.getTransaction();
		tran.begin();
		
		session.delete(existingStudent);
		
		tran.commit();
		session.close();
		sf.close();
	}

}