package klu.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import klu.exception.InvalidInputException;
import klu.exception.StudentNotFoundException;
import klu.model.Student;

@RestController
public class StudentController {

    List<Student> students = new ArrayList<>();

    public StudentController(){
        students.add(new Student(1,"Sai","CSE"));
        students.add(new Student(2,"Ravi","ECE"));
    }

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable int id){

        if(id <= 0){
            throw new InvalidInputException("Student ID must be positive");
        }

        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with ID: "+id));
    }
}