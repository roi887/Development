package org.example.studentdirectory.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "student_records")
public class StudentNew {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String grade;
    private String phone;
    private String address;
    private LocalDate dob;
    private String enrollmentNumber;

    // ✅ No-args constructor
    public StudentNew() {}

    // ✅ Parameterized constructor
    public StudentNew(String name, String email, String grade, String phone,
                      String address, LocalDate dob, String enrollmentNumber) {
        this.name = name;
        this.email = email;
        this.grade = grade;
        this.phone = phone;
        this.address = address;
        this.dob = dob;
        this.enrollmentNumber = enrollmentNumber;
    }

    // ✅ Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }

    public String getEnrollmentNumber() { return enrollmentNumber; }
    public void setEnrollmentNumber(String enrollmentNumber) { this.enrollmentNumber = enrollmentNumber; }
}
