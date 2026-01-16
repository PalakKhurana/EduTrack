package com.example.marks_service.service;
import com.example.marks_service.Entity.Marks;
import com.example.marks_service.config.StudentClient;
import com.example.marks_service.dao.Student;
import com.example.marks_service.dao.StudentMarksResponse;
import com.example.marks_service.dao.StudentResponse;
import com.example.marks_service.repository.MarksRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
@Service
public class MarksService {
    private  static final Logger logger= LoggerFactory.getLogger(MarksService.class);

    @Autowired
    private MarksRepository marksRepository;
    @Autowired
    private StudentClient studentClient;
    public Marks addMarks(Marks marks){
        return marksRepository.save(marks);

    }
    @Autowired
    private WebClient.Builder webClientBuilder;

    public List<Marks> getAllMarks(){
        return marksRepository.findAll();
    }
public Optional<Marks>getMarksById(int id){
        return marksRepository.findById(id);
}
public void deleteMarks(int id){
        marksRepository.deleteById(id);
}
    @CircuitBreaker(name = "studentService", fallbackMethod = "studentFallback")
public  Mono<StudentMarksResponse>getMarksReactive(int id){
        if(id==999){
            return Mono.error(new RuntimeException("forced fail"));
        }
    Marks marks = marksRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Marks not found"));
    int studentId = marks.getStudentId();
    return webClientBuilder.build()
            .get()
            .uri("http://StudentManagementSystem/api/student/find/{id}", studentId)
            .retrieve()
            .bodyToMono(StudentResponse.class)
            .map(studentResponse -> {
                Student student=studentResponse.getData();
                return new StudentMarksResponse(marks,student);
            });
}

    public  Mono<StudentMarksResponse>studentFallback(int id,Throwable e){
        logger.warn("Fallback triggered for getMarksReactive({}) due to: {}",id,e.toString());
        Student fallbbackStudent=new Student();
        fallbbackStudent.setName("Student service is temporarily unavailable. Couldn't load details for id:"+id);

        StudentMarksResponse response=new StudentMarksResponse(null,fallbbackStudent);
        response.setStudent(fallbbackStudent);
        return Mono.just(response);
    }
public StudentMarksResponse getMarksWithStudent(int id){
    Marks marks = marksRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Marks not found"));
    int studentId = marks.getStudentId();

    StudentResponse studentResponse = webClientBuilder.build()
            .get()
            .uri("http://StudentManagementSystem/api/student/find/{id}", studentId)
            .retrieve()
            .bodyToMono(StudentResponse.class)
            .block();

    Student student = studentResponse.getData();
    return new StudentMarksResponse(marks, student);

    //    Student student=studentResponse.getData();



//    StudentResponse studentResponse=studentClient.getStudentById(studentId);
//    Student student=studentResponse.getData();
//    return new StudentMarksResponse(marks,student);

}




//    public Map<String, Object> getMarksWithStudent(int id) {
//        // 1️Get marks data from this service’s database
//        Marks marks = marksRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Marks not found"));
//        //  Get student details from Student microservice
//        Object student = studentClient.getStudentById(marks.getStudentId());
//        //  Combine both into one response
//        Map<String, Object> response = new HashMap<>();
//        response.put("student", student);
//        response.put("marks", marks);
//        return response;
//    }
}
