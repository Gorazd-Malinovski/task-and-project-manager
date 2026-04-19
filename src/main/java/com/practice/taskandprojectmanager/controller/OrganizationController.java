package com.practice.taskandprojectmanager.controller;

import com.practice.taskandprojectmanager.dto.employee.EmployeeResponseDTO;
import com.practice.taskandprojectmanager.dto.organization.OrganizationRequestDTO;
import com.practice.taskandprojectmanager.dto.organization.OrganizationResponseDTO;
import com.practice.taskandprojectmanager.dto.project.ProjectResponseDTO;
import com.practice.taskandprojectmanager.mapper.EmployeeMapper;
import com.practice.taskandprojectmanager.mapper.OrganizationMapper;
import com.practice.taskandprojectmanager.mapper.ProjectMapper;
import com.practice.taskandprojectmanager.model.Organization;
import com.practice.taskandprojectmanager.service.OrganizationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;


@RestController
@RequestMapping("/organizations")
public class OrganizationController {

    private final OrganizationService service;

    public OrganizationController(OrganizationService service)
    {
        this.service=service;
    }


    @PostMapping
    public ResponseEntity<OrganizationResponseDTO> create(@RequestBody OrganizationRequestDTO dto)
    {
        Organization organization=this.service.add(OrganizationMapper.toEntity(dto));

        return ResponseEntity.status(HttpStatus.CREATED).body(OrganizationMapper.toDTO(organization));
    }

    @PatchMapping("/name/{id}")
    public ResponseEntity<OrganizationResponseDTO> updateName(@PathVariable Long id, @RequestBody OrganizationRequestDTO dto)
    {
        Organization organization=this.service.updateName(id,dto.getName());

        return ResponseEntity.status(HttpStatus.OK).body(OrganizationMapper.toDTO(organization));
    }

    @PatchMapping("/location/{id}")
    public ResponseEntity<OrganizationResponseDTO> updateLocation(@PathVariable Long id, @RequestBody OrganizationRequestDTO dto)
    {
        Organization organization=this.service.updateLocation(id,dto.getLocation());

        return ResponseEntity.status(HttpStatus.OK).body(OrganizationMapper.toDTO(organization));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrganizationResponseDTO> update(@PathVariable Long id, @RequestBody OrganizationRequestDTO dto)
    {
        Organization organization=this.service.update(id,dto.getName(),dto.getLocation());

        return ResponseEntity.status(HttpStatus.OK).body(OrganizationMapper.toDTO(organization));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrganizationResponseDTO> readById(@PathVariable Long id)
    {
        return ResponseEntity.status(HttpStatus.OK).body(OrganizationMapper.toDTO(this.service.getById(id)));
    }

    @GetMapping
    public ResponseEntity<List<OrganizationResponseDTO>> readAll()
    {
        return ResponseEntity.status(HttpStatus.OK).body(OrganizationMapper.toDTOList(this.service.getAll()));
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

    @GetMapping("/{id}/employees")
    public ResponseEntity<List<EmployeeResponseDTO>> readEmployees(@PathVariable Long id)
    {
        return ResponseEntity.status(HttpStatus.OK).body(EmployeeMapper.toDTOList(this.service.getEmployees(id)));
    }

    @GetMapping("/{id}/projects")
    public ResponseEntity<List<ProjectResponseDTO>> readProjects(@PathVariable Long id)
    {
        return ResponseEntity.status(HttpStatus.OK).body(ProjectMapper.toDTOList(this.service.getProjects(id)));
    }

    @GetMapping("/name")
    public ResponseEntity<OrganizationResponseDTO> readByName(@RequestParam String name)
    {
        return ResponseEntity.status(HttpStatus.OK).body(OrganizationMapper.toDTO(this.service.getByName(name)));
    }

    @GetMapping("/location")
    public ResponseEntity<List<OrganizationResponseDTO>> readByLocation(@RequestParam String location)
    {
        return ResponseEntity.status(HttpStatus.OK).body(OrganizationMapper.toDTOList(this.service.getByLocation(location)));
    }

    @GetMapping("/contain")
    public ResponseEntity<List<OrganizationResponseDTO>> readByNameContaining(@RequestParam String keyword)
    {
        return ResponseEntity.status(HttpStatus.OK).body(OrganizationMapper.toDTOList(this.service.getByNameContaining(keyword)));
    }

    @GetMapping("/before")
    public ResponseEntity<List<OrganizationResponseDTO>> readByEstablishedBefore(@RequestParam String date)
    {
        return ResponseEntity.status(HttpStatus.OK).body(OrganizationMapper.toDTOList(this.service.getByEstablishedBefore(LocalDateTime.parse(date))));
    }

    @GetMapping("/after")
    public ResponseEntity<List<OrganizationResponseDTO>> readByEstablishedAfter(@RequestParam String date)
    {
        return ResponseEntity.status(HttpStatus.OK).body(OrganizationMapper.toDTOList(this.service.getByEstablishedAfter(LocalDateTime.parse(date))));
    }

    @GetMapping("/search")
    public ResponseEntity<List<OrganizationResponseDTO>> search(@RequestParam(required=false) Long id, @RequestParam(required=false) String name, @RequestParam(required=false) String location)
    {
        return ResponseEntity.status(HttpStatus.OK).body(OrganizationMapper.toDTOList(this.service.search(id,name,location)));
    }
}