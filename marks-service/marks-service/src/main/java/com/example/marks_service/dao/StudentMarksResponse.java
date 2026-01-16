package com.example.marks_service.dao;

import com.example.marks_service.Entity.Marks;

public class StudentMarksResponse {

    private Student student;

    private Marks marks;

    public StudentMarksResponse(Marks marks, Student student) {
        this.marks = marks;
        this.student = student;
    }

    public Marks getMarks() {
        return marks;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public void setMarks(Marks marks) {
        this.marks = marks;
    }
}
