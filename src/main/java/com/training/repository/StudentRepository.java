
package com.training.repository;

import java.util.List;
import java.util.Optional;
import com.training.model.Student;

public interface StudentRepository {

    void save(Student student);

    List<Student> findAll();

    Optional<Student> findById(int id);

    boolean update(Student student);

    boolean deleteById(int id);
}
