package com.example.student.service;

import com.example.student.entity.Student;
import com.example.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudent(){
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id){
        return studentRepository.findById(id).orElse(null);
    }

    public Student createStudent(Student student){
        return studentRepository.save(student);
    }

    public Student updateStudentById(Long id,Student student){
        Student existingStudent = getStudentById(id);
        if(existingStudent == null){
            return null;
        }
        existingStudent.setName(student.getName());
        existingStudent.setCourse(student.getCourse());
        return studentRepository.save(existingStudent);
    }

    public void deleteStudentById(Long id){
        studentRepository.deleteById(id);
    }

    public void deleteAllStudents(){
        studentRepository.deleteAll();
    }

    public Student searchStudentByName(String name){
        List<Student> students = studentRepository.findAll();
        for(Student student : students){
            if(student.getName().equalsIgnoreCase(name)){
                return student;
            }
        }
        return null;
    }
}
