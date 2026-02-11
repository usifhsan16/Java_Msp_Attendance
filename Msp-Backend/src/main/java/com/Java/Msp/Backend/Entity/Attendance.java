package com.Java.Msp.Backend.Entity;

import jakarta.persistence.*;

@Entity
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Attendance_Id;
    private Student student;
    @OneToMany
    private Session session;

    public Attendance(long attendance_Id, Student student, Session session) {
        Attendance_Id = attendance_Id;
        this.student = student;
        session = session;
    }

    public long getAttendance_Id() {
        return Attendance_Id;
    }

    public void setAttendance_Id(long attendance_Id) {
        Attendance_Id = attendance_Id;
    }

    @Override
    public String toString() {
        return "Attendance{" +
                "Attendance_Id=" + Attendance_Id +
                ", student=" + student +
                ", session=" + session +
                '}';
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Session getSession() {
        return session;
    }

    public void setSession(Session session) {
        this.session = session;
    }
}
