package com.example.student.controller;

import com.example.student.entity.Student;
import com.example.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentUIController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public String index(Model model){
        model.addAttribute("students", studentService.getAllStudent());
        model.addAttribute("student", new Student());
        return "index";
    }

    @PostMapping("/add")
    public String addStudent(@ModelAttribute Student student){
        studentService.createStudent(student);
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model){
        Student s = studentService.getStudentById(id);
        if(s == null){
            return "redirect:/students";
        }
        model.addAttribute("student", s);
        return "edit";
    }

    @PostMapping("/update")
    public String updateStudent(@ModelAttribute Student student){
        if(student.getId() != null){
            studentService.updateStudentById(student.getId(), student);
        }
        return "redirect:/students";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id){
        studentService.deleteStudentById(id);
        return "redirect:/students";
    }
}

