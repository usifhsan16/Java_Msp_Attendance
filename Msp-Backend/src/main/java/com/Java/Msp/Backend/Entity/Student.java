package com.Java.Msp.Backend.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
public class Student {
    public Student(long student_Id, String name, String category, LocalDateTime created_At) {
        Student_Id = student_Id;
        this.name = name;
        Category = category;
        Created_At = created_At;
    }

    public long getStudent_Id() {
        return Student_Id;
    }

    public void setStudent_Id(long student_Id) {
        Student_Id = student_Id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return Category;
    }

    public void setCategory(String category) {
        Category = category;
    }

    public LocalDateTime getCreated_At() {
        return Created_At;
    }

    public void setCreated_At(LocalDateTime created_At) {
        Created_At = created_At;
    }

    @Override
    public String toString() {
        return "Student{" +
                "Student_Id=" + Student_Id +
                ", name='" + name + '\'' +
                ", Category='" + Category + '\'' +
                ", Created_At=" + Created_At +
                '}';
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Student_Id;
    private String name;
    private String Category;
    private LocalDateTime Created_At;
}
