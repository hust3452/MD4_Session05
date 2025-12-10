package com.example.demo.service;

import com.example.demo.model.dto.DepartmentDTO;
import com.example.demo.model.entity.Department;
import com.example.demo.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id).orElse(null);
    }

    public Department saveDepartment(DepartmentDTO departmentDTO) {
        return departmentRepository.save(convertDepartmentDTOToDepartment(departmentDTO));
    }

    public Department updateDepartment(Long id, DepartmentDTO departmentDTO) {
        Department department = getDepartmentById(id);
        if (department != null) {
            Department updatedDepartment = convertDepartmentDTOToDepartment(departmentDTO);
            updatedDepartment.setId(id);
            return departmentRepository.save(updatedDepartment);
        }else {
            return null;
        }
    }

    public String deleteDepartmentById(Long id) {
        Department department = getDepartmentById(id);
        if (department != null) {
            departmentRepository.delete(department);
            return "Department deleted successfully";
        }else {
            return "Department not found";
        }
    }

    public Department convertDepartmentDTOToDepartment(DepartmentDTO departmentDTO) {
        return Department
                .builder()
                .departmentName(departmentDTO.getDepartmentName())
                .description(departmentDTO.getDescription())
                .build();
    }
}
