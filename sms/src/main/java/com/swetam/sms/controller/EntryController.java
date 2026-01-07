package com.swetam.sms.controller;

import com.swetam.sms.entity.Students;
import com.swetam.sms.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class EntryController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/students")
    public String listStudents(Model model) {
        List<Students> allStudents = studentService.getAll();
        model.addAttribute("studentList", allStudents);
        return "student"; 
    }

    @GetMapping("/students/new")
    public String createStudentForm(Model model) {
        Students student = new Students(); // Empty object form ke liye
        model.addAttribute("student", student);
        return "create_student"; 
    }

    @PostMapping("/students")
    public String saveStudent(@ModelAttribute("student") Students student) {
        studentService.save(student);
        return "redirect:/students"; 
    }

    @GetMapping("/students/edit/{id}")
    public String editStudentForm(@PathVariable String id, Model model) {
        model.addAttribute("student", studentService.getById(id));
        return "edit_student"; 
    }

    @PostMapping("/students/{id}")
    public String updateStudent(@PathVariable String id, @ModelAttribute("student") Students student) {
        student.setId(id); // Purani ID set karna zaroori hai update ke liye
        studentService.save(student);
        return "redirect:/students";
    }

    // 6. GET: Student ko delete karne ke liye
    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable String id) {
        studentService.delete(id);
        return "redirect:/students"; 
    }
}