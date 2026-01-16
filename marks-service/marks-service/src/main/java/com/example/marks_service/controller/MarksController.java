package com.example.marks_service.controller;

import com.example.marks_service.Entity.Marks;
import com.example.marks_service.dao.StudentMarksResponse;
import com.example.marks_service.service.MarksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/marks")
public class MarksController {
    @Autowired
    private  MarksService marksService;
       @PostMapping("/add")
    public ResponseEntity<Marks>addMarks(@RequestBody Marks marks){
           Marks saveMarks=marksService.addMarks(marks);
           return ResponseEntity.ok(saveMarks);
       }
    @GetMapping("/all")
    public ResponseEntity<List<Marks>> getAllMarks() {
        List<Marks> marksList = marksService.getAllMarks();
        return ResponseEntity.ok(marksList);
    }
    @GetMapping("/{id}")
       public ResponseEntity<Marks> getMarksById(@PathVariable int id) {
           return marksService.getMarksById(id)
                   .map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
       }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMarks(@PathVariable int id) {
        marksService.deleteMarks(id);
        return ResponseEntity.ok("Marks deleted successfully!");
    }
    @GetMapping("/details/{id}")
    public ResponseEntity<StudentMarksResponse> getMarksWithStudent(@PathVariable int id) {
        StudentMarksResponse response = marksService.getMarksWithStudent(id);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/reactive/{id}")
    public Mono<StudentMarksResponse> getMarksReactive(@PathVariable int id){
        return marksService.getMarksReactive(id);
    }
}

