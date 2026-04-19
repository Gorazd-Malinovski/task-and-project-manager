package com.practice.taskandprojectmanager.controller;

import com.practice.taskandprojectmanager.dto.employee.EmployeeResponseDTO;
import com.practice.taskandprojectmanager.dto.project.ProjectResponseDTO;
import com.practice.taskandprojectmanager.dto.task.TaskRequestDTO;
import com.practice.taskandprojectmanager.dto.task.TaskResponseDTO;
import com.practice.taskandprojectmanager.mapper.EmployeeMapper;
import com.practice.taskandprojectmanager.mapper.ProjectMapper;
import com.practice.taskandprojectmanager.mapper.TaskMapper;
import com.practice.taskandprojectmanager.model.Task;
import com.practice.taskandprojectmanager.model.TaskStatus;
import com.practice.taskandprojectmanager.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;


@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service)
    {
        this.service=service;
    }


    @PostMapping("/{employeeID}/{projectID}")
    public ResponseEntity<TaskResponseDTO> create(@PathVariable Long employeeID, @PathVariable Long projectID, @RequestBody TaskRequestDTO dto)
    {
        Task task=this.service.add(TaskMapper.toEntity(dto),employeeID,projectID);

        return ResponseEntity.status(HttpStatus.CREATED).body(TaskMapper.toDTO(task));
    }

    @PatchMapping("/title/{id}")
    public ResponseEntity<TaskResponseDTO> updateTitle(@PathVariable Long id, @RequestBody TaskRequestDTO dto)
    {
        Task task=this.service.updateTitle(id,dto.getTitle());

        return ResponseEntity.status(HttpStatus.OK).body(TaskMapper.toDTO(task));
    }

    @PatchMapping("/status/{id}")
    public ResponseEntity<TaskResponseDTO> updateStatus(@PathVariable Long id, @RequestBody TaskRequestDTO dto)
    {
        Task task=this.service.updateStatus(id,dto.getStatus());

        return ResponseEntity.status(HttpStatus.OK).body(TaskMapper.toDTO(task));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> update(@PathVariable Long id, @RequestBody TaskRequestDTO dto)
    {
        Task task=this.service.update(id,dto.getTitle(),dto.getStatus());

        return ResponseEntity.status(HttpStatus.OK).body(TaskMapper.toDTO(task));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> readById(@PathVariable Long id)
    {
        return ResponseEntity.status(HttpStatus.OK).body(TaskMapper.toDTO(this.service.getById(id)));
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> readAll()
    {
        return ResponseEntity.status(HttpStatus.OK).body(TaskMapper.toDTOList(this.service.getAll()));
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

    @GetMapping("/{id}/employee")
    public ResponseEntity<EmployeeResponseDTO> readEmployee(@PathVariable Long id)
    {
        return ResponseEntity.status(HttpStatus.OK).body(EmployeeMapper.toDTO(this.service.getEmployee(id)));
    }

    @GetMapping("/{id}/project")
    public ResponseEntity<ProjectResponseDTO> readProject(@PathVariable Long id)
    {
        return ResponseEntity.status(HttpStatus.OK).body(ProjectMapper.toDTO(this.service.getProject(id)));
    }

    @GetMapping("/title")
    public ResponseEntity<List<TaskResponseDTO>> readByTitle(@RequestParam String title)
    {
        return ResponseEntity.status(HttpStatus.OK).body(TaskMapper.toDTOList(this.service.getByTitle(title)));
    }

    @GetMapping("/contain")
    public ResponseEntity<List<TaskResponseDTO>> readByTitleContaining(@RequestParam String keyword)
    {
        return ResponseEntity.status(HttpStatus.OK).body(TaskMapper.toDTOList(this.service.getByTitleContaining(keyword)));
    }

    @GetMapping("/status")
    public ResponseEntity<List<TaskResponseDTO>> readByStatus(@RequestParam TaskStatus status)
    {
        return ResponseEntity.status(HttpStatus.OK).body(TaskMapper.toDTOList(this.service.getByStatus(status)));
    }

    @GetMapping("/before")
    public ResponseEntity<List<TaskResponseDTO>> readByAssignedBefore(@RequestParam String date)
    {
        return ResponseEntity.status(HttpStatus.OK).body(TaskMapper.toDTOList(this.service.getByAssignedBefore(LocalDateTime.parse(date))));
    }

    @GetMapping("/after")
    public ResponseEntity<List<TaskResponseDTO>> readByAssignedAfter(@RequestParam String date)
    {
        return ResponseEntity.status(HttpStatus.OK).body(TaskMapper.toDTOList(this.service.getByAssignedAfter(LocalDateTime.parse(date))));
    }

    @GetMapping("/employee/{employeeID}/project/{projectID}")
    public ResponseEntity<List<TaskResponseDTO>> readByEmployeeIdAndProjectId(@PathVariable Long employeeID, @PathVariable Long projectID)
    {
        return ResponseEntity.status(HttpStatus.OK).body(TaskMapper.toDTOList(this.service.getByEmployeeIdAndProjectId(employeeID,projectID)));
    }

    @GetMapping("/employee/{employeeID}")
    public ResponseEntity<List<TaskResponseDTO>> readByStatusAndEmployeeId(@RequestParam TaskStatus status, @PathVariable Long employeeID)
    {
        return ResponseEntity.status(HttpStatus.OK).body(TaskMapper.toDTOList(this.service.getByStatusAndEmployeeId(status,employeeID)));
    }

    @GetMapping("/project/{projectID}")
    public ResponseEntity<List<TaskResponseDTO>> readByStatusAndProjectId(@RequestParam TaskStatus status, @PathVariable Long projectID)
    {
        return ResponseEntity.status(HttpStatus.OK).body(TaskMapper.toDTOList(this.service.getByStatusAndProjectId(status,projectID)));
    }
}