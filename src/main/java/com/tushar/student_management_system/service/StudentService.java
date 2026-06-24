package com.tushar.student_management_system.service;

import com.tushar.student_management_system.dto.StudentDto;
import com.tushar.student_management_system.entity.Student;
import com.tushar.student_management_system.exception.StudentNotFoundException;
import com.tushar.student_management_system.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student saveStudent(StudentDto studentDto) {

        Student student = new Student();

        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        student.setCourse(studentDto.getCourse());
        student.setAge(studentDto.getAge());

        return studentRepository.save(student);
    }


    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with id " + id));
    }

    public Student updateStudent(Long id, Student student) {
        Student existingStudent = studentRepository.findById(id).orElse(null);  // Use Because to check User exist in database or not

        if (existingStudent != null) {
            existingStudent.setName(student.getName());
            existingStudent.setEmail(student.getEmail());
            existingStudent.setCourse(student.getCourse());
            existingStudent.setAge(student.getAge());
            return studentRepository.save(existingStudent);
        }
        return null;
    }

    public String deleteStudentById(Long id) {
        studentRepository.deleteById(id);
        return "Student with id: " + id + " has been deleted";
    }
}


