
package com.training.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.training.model.Student;
import com.training.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void registerStudent(Student student) {

        validateStudent(student);

        boolean emailExists = studentRepository.findAll().stream()
                .anyMatch(s -> s.getEmail().equalsIgnoreCase(student.getEmail()));

        if (emailExists) {
            throw new IllegalArgumentException("Email already exists!");
        }

        studentRepository.save(student);
        System.out.println("Student registered successfully!");
        System.out.println("Generated Student ID: " + student.getId());
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> findStudentById(int id) {
        return studentRepository.findById(id);
    }

    public void updateStudent(Student student) {

        validateStudent(student);

        Optional<Student> existing =
                studentRepository.findById(student.getId());

        if (existing.isEmpty()) {
            System.out.println("Student not found!");
            return;
        }

        boolean duplicateEmail = studentRepository.findAll().stream()
                .anyMatch(s -> s.getEmail().equalsIgnoreCase(student.getEmail())
                        && s.getId() != student.getId());

        if (duplicateEmail) {
            throw new IllegalArgumentException("Email already exists!");
        }

        studentRepository.update(student);
        System.out.println("Student updated successfully!");
    }

    public void deleteStudent(int id) {

        if (studentRepository.deleteById(id)) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    private void validateStudent(Student student) {

        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null!");
        }

        if (student.getFullName() == null
                || student.getFullName().trim().length() < 2) {
            throw new IllegalArgumentException(
                    "Name must contain at least 2 characters!");
        }

        if (student.getEmail() == null
                || !student.getEmail().matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Enter a valid email!");
        }

        if (student.getCourse() == null
                || student.getCourse().trim().isEmpty()) {
            throw new IllegalArgumentException("Course is required!");
        }

        if (student.getAge() < 16 || student.getAge() > 100) {
            throw new IllegalArgumentException(
                    "Age must be between 16 and 100!");
        }
    }
}
