package org.example.studentdirectory.service;

import org.example.studentdirectory.entity.StudentNew;
import org.example.studentdirectory.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // ✅ Save a new student
    public StudentNew save(StudentNew student) {
        return repository.save(student);
    }

    // ✅ Get all students
    public List<StudentNew> getAll() {
        return repository.findAll();
    }

    // ✅ Get a student by ID
    public StudentNew getById(Long id) {
        Optional<StudentNew> student = repository.findById(id);
        return student.orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));
    }

    // ✅ Update a student by ID
    public StudentNew update(Long id, StudentNew updatedStudent) {
        StudentNew existingStudent = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));

        // Update all fields
        existingStudent.setName(updatedStudent.getName());
        existingStudent.setEmail(updatedStudent.getEmail());
        existingStudent.setGrade(updatedStudent.getGrade());
        existingStudent.setPhone(updatedStudent.getPhone());
        existingStudent.setAddress(updatedStudent.getAddress());
        existingStudent.setDob(updatedStudent.getDob());
        existingStudent.setEnrollmentNumber(updatedStudent.getEnrollmentNumber());

        // Save updated student
        return repository.save(existingStudent);
    }

    // ✅ Delete a student by ID
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Student not found with ID: " + id);
        }
        repository.deleteById(id);
    }
}
