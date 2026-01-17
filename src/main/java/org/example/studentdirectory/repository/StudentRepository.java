package org.example.studentdirectory.repository;

import org.example.studentdirectory.entity.StudentNew;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<StudentNew, Long> {
    // No extra methods needed for basic CRUD
}
