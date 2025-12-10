package com.example.demo.controller;

import com.example.demo.model.dto.DepartmentDTO;
import com.example.demo.model.entity.Department;
import com.example.demo.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartments() {
        return new ResponseEntity<>(departmentService.getAllDepartments(), HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<Department> addDepartment(@RequestBody DepartmentDTO departmentDTO) {
        return new ResponseEntity<>(departmentService.saveDepartment(departmentDTO),HttpStatus.CREATED);
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<Department> editDepartment(@PathVariable Long id, @RequestBody DepartmentDTO departmentDTO) {
        Department updateDepartment = departmentService.updateDepartment(id,departmentDTO);
        return ResponseEntity.ok(updateDepartment);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable Long id) {
        return new ResponseEntity<>(departmentService.deleteDepartmentById(id),HttpStatus.OK);

    }

}
