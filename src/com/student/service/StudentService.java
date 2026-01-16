package com.student.service;

import com.student.dao.StudentRepository;
import com.student.model.Student;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class StudentService {
    private final StudentRepository repository;

    public StudentService() {
        this.repository = new StudentRepository();
    }

    public void addStudent(Student student) throws IOException {
        // Basic validation could go here
        repository.save(student);
    }

    public List<Student> getAllStudents() throws IOException {
        return repository.findAll();
    }

    public Student getStudentById(String id) throws IOException {
        return repository.findAll().stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public boolean updateStudent(Student updatedStudent) throws IOException {
        List<Student> students = repository.findAll();
        boolean found = false;
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(updatedStudent.getId())) {
                students.set(i, updatedStudent);
                found = true;
                break;
            }
        }
        if (found) {
            repository.saveAll(students);
        }
        return found;
    }

    public boolean deleteStudent(String id) throws IOException {
        List<Student> students = repository.findAll();
        boolean removed = students.removeIf(s -> s.getId().equals(id));
        if (removed) {
            repository.saveAll(students);
        }
        return removed;
    }
}
