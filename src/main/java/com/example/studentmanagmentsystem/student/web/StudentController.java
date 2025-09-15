package com.example.studentmanagmentsystem.student.web;

import com.example.studentmanagmentsystem.student.model.Student;
import com.example.studentmanagmentsystem.student.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")

public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service){
        this.service = service;
    }

    @GetMapping
    public List<Student> list(){
        return service.list();
    }

    @GetMapping("/{id}")
    public Student get(@PathVariable Long id){
        return service.get(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student create(@Valid @RequestBody Student s){
        return service.create(s);
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @Valid @RequestBody Student s){
        return service.update(id,s);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}
