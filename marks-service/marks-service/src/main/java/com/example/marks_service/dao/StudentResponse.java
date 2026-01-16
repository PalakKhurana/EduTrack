package com.example.marks_service.dao;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class StudentResponse {
    private int statusCode;
    private String message;
    private Student data;

}
