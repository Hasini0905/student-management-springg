
package com.training.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Repository;

import com.training.model.Student;

@Repository
public class InMemoryStudentRepository implements StudentRepository {

    private final List<Student> students = new ArrayList<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);

    @Override
    public void save(Student student) {
        student.setId(idGenerator.getAndIncrement());
        students.add(student);
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    @Override
    public Optional<Student> findById(int id) {
        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst();
    }

    @Override
    public boolean update(Student updatedStudent) {

        Optional<Student> existing = findById(updatedStudent.getId());

        if (existing.isPresent()) {
            Student student = existing.get();

            student.setFullName(updatedStudent.getFullName());
            student.setEmail(updatedStudent.getEmail());
            student.setCourse(updatedStudent.getCourse());
            student.setAge(updatedStudent.getAge());

            return true;
        }

        return false;
    }

    @Override
    public boolean deleteById(int id) {
        return students.removeIf(student -> student.getId() == id);
    }
}
