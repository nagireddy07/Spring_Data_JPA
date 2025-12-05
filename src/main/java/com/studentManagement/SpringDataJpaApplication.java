package com.studentManagement;

//import com.studentManagement.model.Student;
import com.studentManagement.repo.StudentRepo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringDataJpaApplication {


	public static void main(String[] args) {
		ApplicationContext context =SpringApplication.run(SpringDataJpaApplication.class, args);
		
		StudentRepo repo = context.getBean(StudentRepo.class);
//		Student s1 = context.getBean(Student.class);
//		Student s2 = context.getBean(Student.class);
//		Student s3 = context.getBean(Student.class);
		
//		s1.setrollNo(101);
//		s1.setName("Venky");
//		s1.setMarks(90);
//		
//		s2.setrollNo(102);
//		s2.setName("Ram");
//		s2.setMarks(92);
//		
//		s3.setrollNo(103);
//		s3.setName("Raj");
//		s3.setMarks(80);
//
//		repo.save(s2);
//		repo.save(s3);
		
		System.out.println(repo.findById(101));
		System.out.println(repo.findByName("Venky"));
		System.out.println(repo.findByMarksGreaterThan(89));
	}

}
