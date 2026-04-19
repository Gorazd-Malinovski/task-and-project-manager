package com.practice.taskandprojectmanager.controller;

import com.practice.taskandprojectmanager.dto.employee.EmployeeRequestDTO;
import com.practice.taskandprojectmanager.dto.employee.EmployeeResponseDTO;
import com.practice.taskandprojectmanager.dto.organization.OrganizationResponseDTO;
import com.practice.taskandprojectmanager.dto.task.TaskResponseDTO;
import com.practice.taskandprojectmanager.mapper.EmployeeMapper;
import com.practice.taskandprojectmanager.mapper.OrganizationMapper;
import com.practice.taskandprojectmanager.mapper.TaskMapper;
import com.practice.taskandprojectmanager.model.Employee;
import com.practice.taskandprojectmanager.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;


@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service)
    {
        this.service=service;
    }


    @PostMapping("/{organizationID}")
    public ResponseEntity<EmployeeResponseDTO> create(@PathVariable Long organizationID, @RequestBody EmployeeRequestDTO dto)
    {
        Employee employee=this.service.add(EmployeeMapper.toEntity(dto),organizationID);

        return ResponseEntity.status(HttpStatus.CREATED).body(EmployeeMapper.toDTO(employee));
    }

    @PatchMapping("/firstname/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateFirstName(@PathVariable Long id, @RequestBody EmployeeRequestDTO dto)
    {
        Employee employee=this.service.updateFirstName(id,dto.getFirstName());

        return ResponseEntity.status(HttpStatus.OK).body(EmployeeMapper.toDTO(employee));
    }

    @PatchMapping("/lastname/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateLastName(@PathVariable Long id, @RequestBody EmployeeRequestDTO dto)
    {
        Employee employee=this.service.updateLastName(id,dto.getLastName());

        return ResponseEntity.status(HttpStatus.OK).body(EmployeeMapper.toDTO(employee));
    }

    @PatchMapping("/email/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmail(@PathVariable Long id, @RequestBody EmployeeRequestDTO dto)
    {
        Employee employee=this.service.updateEmail(id,dto.getEmail());

        return ResponseEntity.status(HttpStatus.OK).body(EmployeeMapper.toDTO(employee));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> update(@PathVariable Long id, @RequestBody EmployeeRequestDTO dto)
    {
        Employee employee=this.service.update(id,dto.getFirstName(),dto.getLastName(),dto.getEmail());

        return ResponseEntity.status(HttpStatus.OK).body(EmployeeMapper.toDTO(employee));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> readById(@PathVariable Long id)
    {
        return ResponseEntity.status(HttpStatus.OK).body(EmployeeMapper.toDTO(this.service.getById(id)));
    }

    @GetMapping
    public ResponseEntity<List<EmployeeResponseDTO>> readAll()
    {
        return ResponseEntity.status(HttpStatus.OK).body(EmployeeMapper.toDTOList(this.service.getAll()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id)
    {
        this.service.removeById(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/count")
    public ResponseEntity<Long> count()
    {
        return ResponseEntity.status(HttpStatus.OK).body(this.service.count());
    }

    @GetMapping("/{id}/organization")
    public ResponseEntity<OrganizationResponseDTO> readOrganization(@PathVariable Long id)
    {
        return ResponseEntity.status(HttpStatus.OK).body(OrganizationMapper.toDTO(this.service.getOrganization(id)));
    }

    @GetMapping("/{id}/tasks")
    public ResponseEntity<List<TaskResponseDTO>> readTasks(@PathVariable Long id)
    {
        return ResponseEntity.status(HttpStatus.OK).body(TaskMapper.toDTOList(this.service.getTasks(id)));
    }

    @GetMapping("/firstname")
    public ResponseEntity<List<EmployeeResponseDTO>> readByFirstName(@RequestParam String firstName)
    {
        return ResponseEntity.status(HttpStatus.OK).body(EmployeeMapper.toDTOList(this.service.getByFirstName(firstName)));
    }

    @GetMapping("/lastname")
    public ResponseEntity<List<EmployeeResponseDTO>> readByLastName(@RequestParam String lastName)
    {
        return ResponseEntity.status(HttpStatus.OK).body(EmployeeMapper.toDTOList(this.service.getByLastName(lastName)));
    }

    @GetMapping("/email")
    public ResponseEntity<EmployeeResponseDTO> readByEmail(@RequestParam String email)
    {
        return ResponseEntity.status(HttpStatus.OK).body(EmployeeMapper.toDTO(this.service.getByEmail(email)));
    }

    @GetMapping("/position")
    public ResponseEntity<List<EmployeeResponseDTO>> readByPosition(@RequestParam String position)
    {
        return ResponseEntity.status(HttpStatus.OK).body(EmployeeMapper.toDTOList(this.service.getByPosition(position)));
    }

    @GetMapping("/before")
    public ResponseEntity<List<EmployeeResponseDTO>> readByJoinedBefore(@RequestParam String date)
    {
        return ResponseEntity.status(HttpStatus.OK).body(EmployeeMapper.toDTOList(this.service.getByJoinedBefore(LocalDateTime.parse(date))));
    }

    @GetMapping("/after")
    public ResponseEntity<List<EmployeeResponseDTO>> readByJoinedAfter(@RequestParam String date)
    {
        return ResponseEntity.status(HttpStatus.OK).body(EmployeeMapper.toDTOList(this.service.getByJoinedAfter(LocalDateTime.parse(date))));
    }

    @GetMapping("/search")
    public ResponseEntity<List<EmployeeResponseDTO>> search(@RequestParam(required=false) Long id, @RequestParam(required=false) String firstName, @RequestParam(required=false) String lastName, @RequestParam(required=false) String email, @RequestParam(required=false) String position)
    {
        return ResponseEntity.status(HttpStatus.OK).body(EmployeeMapper.toDTOList(this.service.search(id,firstName,lastName,email,position)));
    }
}