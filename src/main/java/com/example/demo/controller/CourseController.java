package com.example.demo.controller;

import com.example.demo.model.dto.CourseDTO;
import com.example.demo.model.dto.DepartmentDTO;
import com.example.demo.model.entity.Course;
import com.example.demo.model.entity.Department;
import com.example.demo.service.CourseService;
import com.example.demo.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
public class CourseController {
    @Autowired
    private CourseService courseService;

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourse() {
        return new ResponseEntity<>(courseService.getAllCourse(), HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<Course> addCourse(@RequestBody CourseDTO courseDTO) {
        return new ResponseEntity<>(courseService.saveCourse(courseDTO),HttpStatus.CREATED);
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<Course> editCourse(@PathVariable Long id, @RequestBody CourseDTO courseDTO) {
        Course updateCourse = courseService.updateCourse(id,courseDTO);
        return ResponseEntity.ok(updateCourse);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable Long id) {
        return new ResponseEntity<>(courseService.deleteCourseById(id),HttpStatus.OK);

    }
}
