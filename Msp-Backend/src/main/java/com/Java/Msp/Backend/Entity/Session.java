package com.Java.Msp.Backend.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class Session {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long Session_Id;
    private LocalDateTime Seesion_Date;

    public Session(long session_Id, LocalDateTime seesion_Date) {
        Session_Id = session_Id;
        Seesion_Date = seesion_Date;
    }

    public long getSession_Id() {
        return Session_Id;
    }

    public void setSession_Id(long session_Id) {
        Session_Id = session_Id;
    }

    public LocalDateTime getSeesion_Date() {
        return Seesion_Date;
    }

    public void setSeesion_Date(LocalDateTime seesion_Date) {
        Seesion_Date = seesion_Date;
    }

    @Override
    public String toString() {
        return "Session{" +
                "Session_Id=" + Session_Id +
                ", Seesion_Date=" + Seesion_Date +
                '}';
    }
}
