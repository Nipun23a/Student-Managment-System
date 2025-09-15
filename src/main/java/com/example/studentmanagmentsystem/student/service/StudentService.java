package com.example.studentmanagmentsystem.student.service;

import com.example.studentmanagmentsystem.common.DuplicateEmailException;
import com.example.studentmanagmentsystem.common.StudentNotFoundException;
import com.example.studentmanagmentsystem.student.model.Student;
import com.example.studentmanagmentsystem.student.repo.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo){
        this.repo = repo;
    }
    public List<Student> list(){
        return repo.findAll();
    }
    public Student get(Long id){
        return repo.findById(id)
                .orElseThrow(()-> new StudentNotFoundException(id));
    }
    public Student create(Student s){
        if (repo.existsByEmail(s.getEmail()))
            throw  new DuplicateEmailException(s.getEmail());
        return repo.save(s);
    }

    public Student update(Long id, Student s){
        Student existing = get(id);
        if (!existing.getEmail().equals(s.getEmail()) && repo.existsByEmail(s.getEmail())){
            throw  new DuplicateEmailException(s.getEmail());
        }
        existing.setName(s.getName());
        existing.setEmail(s.getEmail());
        existing.setDob(s.getDob());
        return repo.save(existing);
    }

    public void delete(Long id){
        Student existing = get(id);
        repo.delete(existing);
    }
}
