
package com.training;

import java.util.Optional;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.training.model.Student;
import com.training.service.StudentService;

public class MainApp {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        StudentService service = context.getBean(StudentService.class);

        try {
            // Register three students
            System.out.println("\n===== REGISTER STUDENTS =====");

            service.registerStudent(
                    new Student(0, "Hasini", "hasini@gmail.com", "Java", 22));

            service.registerStudent(
                    new Student(0, "Ananya", "ananya@gmail.com", "Python", 23));

            service.registerStudent(
                    new Student(0, "Rahul", "rahul@gmail.com", "Angular", 24));

            // Display all students
            System.out.println("\n===== ALL STUDENTS =====");
            service.getAllStudents().forEach(System.out::println);

            // Search existing student
            System.out.println("\n===== SEARCH STUDENT =====");
            Optional<Student> found = service.findStudentById(1);
            System.out.println(found.orElse(null));

            // Search missing student
            System.out.println("\n===== SEARCH MISSING STUDENT =====");
            System.out.println(service.findStudentById(99).orElse(null));

            // Update student
            System.out.println("\n===== UPDATE STUDENT =====");
            service.updateStudent(
                    new Student(2, "Ananya", "ananya@gmail.com", "Data Science", 23));

            // Display after update
            service.getAllStudents().forEach(System.out::println);

            // Delete student
            System.out.println("\n===== DELETE STUDENT =====");
            service.deleteStudent(3);

            // Display after delete
            System.out.println("\n===== FINAL STUDENT LIST =====");
            service.getAllStudents().forEach(System.out::println);

            // Test invalid input
            System.out.println("\n===== VALIDATION TEST =====");

            try {
                service.registerStudent(
                        new Student(0, "A", "wrong-email", "Java", 12));
            } catch (IllegalArgumentException e) {
                System.out.println("Validation Error: " + e.getMessage());
            }

        } finally {
            context.close();
        }
    }
}
