package vn.edu.eiu.student_view.lab6.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Student {
    @Id
    private String studentId;

    private String name;
    private int yearOfBirth;
    private double gpa;

    @ManyToOne
    @JoinColumn(name = "major_id")
    private Major major;

    // getters and setters
}