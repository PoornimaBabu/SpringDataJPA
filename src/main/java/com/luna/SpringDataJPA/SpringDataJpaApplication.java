package com.luna.SpringDataJPA;

import com.luna.SpringDataJPA.model.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Optional;

@SpringBootApplication
public class SpringDataJpaApplication {

	public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(SpringDataJpaApplication.class, args);

        StudentRepo studentRepo = context.getBean(StudentRepo.class);

        Student s1 = context.getBean(Student.class);
        Student s2 = context.getBean(Student.class);
        Student s3 = context.getBean(Student.class);

//        s1.setSid(100);
//        s1.setName("Poornima");
//        s1.setMarks(97);
//
//        s2.setSid(101);
//        s2.setName("Prasath");
//        s2.setMarks(89);
//
        s3.setSid(102);
        s3.setName("Sundal");
        s3.setMarks(77);
//
//        studentRepo.save(s1);
//        studentRepo.save(s2);
        studentRepo.save(s3);
        studentRepo.delete(s2);
//        System.out.println(studentRepo.findAll());
//
//        Optional<Student> stud = studentRepo.findById(100);
//        System.out.println("Stud Name" + studentRepo.findByName("Poornima"));


	}

}
