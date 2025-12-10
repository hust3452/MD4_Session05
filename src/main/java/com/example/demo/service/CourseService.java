package com.example.demo.service;

import com.example.demo.model.dto.CourseDTO;
import com.example.demo.model.dto.DepartmentDTO;
import com.example.demo.model.entity.Course;
import com.example.demo.model.entity.Department;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;

    public List<Course> getAllCourse() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    public Course saveCourse(CourseDTO courseDTO) {
        return courseRepository.save(convertCourseDTOToCourse(courseDTO));
    }

    public Course updateCourse(Long id, CourseDTO courseDTO) {
        Course course = getCourseById(id);
        if (course != null) {
            Course updatedCourse = convertCourseDTOToCourse(courseDTO);
            updatedCourse.setId(id);
            return courseRepository.save(updatedCourse);
        }else {
            return null;
        }
    }

    public String deleteCourseById(Long id) {
        Course course = getCourseById(id);
        if (course != null) {
            courseRepository.delete(course);
            return "Department deleted successfully";
        }else {
            return "Department not found";
        }
    }

    public Course convertCourseDTOToCourse(CourseDTO courseDTO) {
        return Course
                .builder()
                .courseName(courseDTO.getCourseName())
                .description(courseDTO.getDescription())
                .duration(courseDTO.getDuration())
                .build();
    }
}
