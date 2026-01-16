package com.example.marks_service.config;


import com.example.marks_service.dao.StudentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value="StudentManagementSystem")
public interface StudentClient {
    @GetMapping("api/student/find/{id}")
    StudentResponse getStudentById(@PathVariable("id")int id);
}
