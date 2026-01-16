// java
package com.studentmanagement.service.impl;

import com.studentmanagement.dao.Student;
import com.studentmanagement.dao.UpdateStudent;
import com.studentmanagement.entity.StudentEntity;
import com.studentmanagement.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UnitTestService {

    @InjectMocks
    private StudentManagementServiceImpl service;

    @Mock
    private StudentRepository studentRepository;

    @Test
    void addStudent_shouldReturnSavedEntity() {
        Student dao = Student.builder()
                .name("Alice")
                .email("alice@example.com")
                .grade("A")
                .marks(95.0)
                .subject("Math")
                .phone(1234567890)
                .build();

        StudentEntity saved = new StudentEntity();
        saved.setId(1);
        saved.setName(dao.getName());
        when(studentRepository.save(any(StudentEntity.class))).thenReturn(saved);

        StudentEntity result = service.addStudent(dao);

        assertNotNull(result);
        assertEquals(1, result.getId());
        verify(studentRepository).save(any(StudentEntity.class));
    }

    @Test
    void getStudentById_whenFound_returnsOptionalWithEntity() {
        StudentEntity entity = new StudentEntity();
        entity.setId(2);
        entity.setName("Bob");
        when(studentRepository.findById(2)).thenReturn(Optional.of(entity));

        Optional<StudentEntity> opt = service.getStudentById(2);

        assertTrue(opt.isPresent());
        assertEquals(2, opt.get().getId());
        verify(studentRepository).findById(2);
    }

    @Test
    void getStudentById_whenNotFound_throwsStudentNotFoundException() {
        when(studentRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(com.studentmanagement.exceptions.StudentNotFoundException.class, () -> service.getStudentById(99));
        verify(studentRepository).findById(99);
    }

    @Test
    void getAllStudent_returnsList() {
        StudentEntity a = new StudentEntity(); a.setId(1); a.setName("A");
        StudentEntity b = new StudentEntity(); b.setId(2); b.setName("B");
        when(studentRepository.findAll()).thenReturn(Arrays.asList(a, b));

        List<StudentEntity> all = service.getAllStudent();

        assertEquals(2, all.size());
        verify(studentRepository).findAll();
    }

    @Test
    void updateStudent_whenNotFound_returnsNull() {
        when(studentRepository.findById(5)).thenReturn(Optional.empty());

        UpdateStudent updates = new UpdateStudent();
        StudentEntity result = service.updateStudent(5, updates);

        assertNull(result);
        verify(studentRepository).findById(5);
        verify(studentRepository, never()).save(any());
    }

    @Test
    void softDeleteStudent_whenFound_marksDeletedAndSaves() {
        StudentEntity entity = new StudentEntity();
        entity.setId(7);
        entity.setDeleted(false);
        when(studentRepository.findById(7)).thenReturn(Optional.of(entity));
        when(studentRepository.save(any(StudentEntity.class))).thenAnswer(i -> i.getArgument(0));

        boolean deleted = service.softDeleteStudent(7);

        assertTrue(deleted);
        ArgumentCaptor<StudentEntity> captor = ArgumentCaptor.forClass(StudentEntity.class);
        verify(studentRepository).save(captor.capture());
        assertTrue(Boolean.TRUE.equals(captor.getValue().getDeleted()));
    }

    @Test
    void softDeleteStudent_whenNotFound_returnsFalse() {
        when(studentRepository.findById(123)).thenReturn(Optional.empty());

        boolean deleted = service.softDeleteStudent(123);

        assertFalse(deleted);
        verify(studentRepository).findById(123);
        verify(studentRepository, never()).save(any());
    }
}
