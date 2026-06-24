package com.tushar.student_management_system.service;

import com.tushar.student_management_system.dto.StudentDto;
import com.tushar.student_management_system.entity.Student;
import com.tushar.student_management_system.exception.StudentNotFoundException;
import com.tushar.student_management_system.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {
    @Mock
    private StudentRepository studentRepository;    // Creates fake repository
    @InjectMocks
    private StudentService studentService;  // inject mock repository
    @Test
    void testSaveStudent() {

        StudentDto dto =
                new StudentDto("Tushar",
                        "tushar@gmail.com",
                        "Java",
                        23);

        Student student =
                new Student(1L,
                        "Tushar",
                        "tushar@gmail.com",
                        "Java",
                        23);

        when(studentRepository.save(any(Student.class)))
                .thenReturn(student);

        Student savedStudent =
                studentService.saveStudent(dto);

        assertEquals("Tushar",
                savedStudent.getName());

    }
    @Test
    void testGetStudentById() {

        Student student = new Student(
                1L,
                "Tushar",
                "tushar@gmail.com",
                "Java",
                23);

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        Student foundStudent = studentService.getStudentById(1L);

        assertEquals("Tushar", foundStudent.getName());
    }
    @Test
    void testGetStudentByIdNotFound() {

        when(studentRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(StudentNotFoundException.class,
                () -> studentService.getStudentById(1L));
    }
    @Test
    void testDeleteStudentById() {

        String result = studentService.deleteStudentById(1L);

        assertEquals(
                "Student with id: 1 has been deleted",
                result);

        verify(studentRepository).deleteById(1L);
    }
}
