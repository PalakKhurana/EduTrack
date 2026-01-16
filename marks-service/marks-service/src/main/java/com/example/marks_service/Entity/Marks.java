package com.example.marks_service.Entity;
import jakarta.persistence.*;
import lombok.*;
@Getter
@Setter
@ToString
@NoArgsConstructor
@Data
@Entity

public class Marks {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int studentId;  //from student management database
    private String subject;
    private Double marks;



}
