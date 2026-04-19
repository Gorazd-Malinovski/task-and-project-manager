package com.practice.taskandprojectmanager.mapper;

import com.practice.taskandprojectmanager.dto.employee.EmployeeRequestDTO;
import com.practice.taskandprojectmanager.dto.employee.EmployeeResponseDTO;
import com.practice.taskandprojectmanager.model.Employee;

import java.util.List;

public class EmployeeMapper {

    public static Employee toEntity(EmployeeRequestDTO dto)
    {
        Employee employee=new Employee();

        employee.setFirstName(dto.getFirstName());

        employee.setLastName(dto.getLastName());

        employee.setEmail(dto.getEmail());

        employee.setPosition(dto.getPosition());

        return employee;
    }

    public static EmployeeResponseDTO toDTO(Employee employee)
    {
        EmployeeResponseDTO dto=new EmployeeResponseDTO();

        dto.setId(employee.getId());

        dto.setFirstName(employee.getFirstName());

        dto.setLastName(employee.getLastName());

        dto.setEmail(employee.getEmail());

        dto.setPosition(employee.getPosition());

        return dto;
    }

    public static List<EmployeeResponseDTO> toDTOList(List<Employee> employees)
    {
        return employees.stream().map(EmployeeMapper::toDTO).toList();
    }
}