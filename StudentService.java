package com.example.dataJPAdemo.service;
@Service
public class StudentService {
    Repo r;
    public Student getAllStudents() {
        return r.findAll();
    }
}
