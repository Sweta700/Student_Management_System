package com.swetam.sms.service;

import com.swetam.sms.entity.Students;
import com.swetam.sms.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Students> getAll() {
        return studentRepository.findAll();
    }

    // Naya save karne ya purana update karne ke liye
    public void save(Students student) {
        studentRepository.save(student);
    }

    public Students getById(String id) {
        return studentRepository.findById(id).get();
    }

    public void delete(String id) {
        studentRepository.deleteById(id);
    }
}