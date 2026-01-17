package org.example.studentdirectory.controller;
import org.springframework.web.bind.annotation.CrossOrigin;

import org.example.studentdirectory.entity.StudentNew;
import org.example.studentdirectory.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = {"http://127.0.0.1:5500", "http://localhost:5500"})
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // ✅ Create a new student
    @PostMapping
    public StudentNew createStudent(@RequestBody StudentNew student) {
        return service.save(student);
    }
    @PutMapping("/{id}")
    public StudentNew updateStudent(@PathVariable Long id, @RequestBody StudentNew student) {
        return service.update(id, student);
    }

    // ✅ Get all students
    @GetMapping
    public List<StudentNew> getAllStudents() {
        return service.getAll();
    }

    // ✅ Get a student by ID
    @GetMapping("/{id}")
    public StudentNew getStudentById(@PathVariable Long id) {
        return service.getById(id);
    }

    // ✅ Delete a student by ID
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        service.delete(id);
        return "Student deleted successfully with ID: " + id;
    }
}
