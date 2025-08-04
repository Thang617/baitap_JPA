package com.cybersoft.demospringjpa09.Service;

import com.cybersoft.demospringjpa09.DTO.StudentDTO;

import java.util.List;
import java.util.Optional;

public interface StudentService {
    List<StudentDTO> getAllStudents();
    Optional<StudentDTO> getStudentById(int id);
    StudentDTO addStudent(StudentDTO studentDTO);
    StudentDTO updateStudent(int id, StudentDTO studentDTO);
    void deleteStudent(int id);
}
