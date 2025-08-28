package com.codeqithmosh.SpringJDBCEx;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringJdbcExApplication {

	public static void main(String[] args) {

       ApplicationContext con = SpringApplication.run(SpringJdbcExApplication.class, args);
       Student st = con.getBean(Student.class);
       st.setFirstName("Hanna");
       st.setRollNo(2);

       StudentService service = con.getBean(StudentService.class);

       service.addStudent(st);

       List<Student> students = service.getStudents();
       System.out.println(students);
	}


}
