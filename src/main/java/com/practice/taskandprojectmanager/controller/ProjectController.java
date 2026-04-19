package com.practice.taskandprojectmanager.controller;

import com.practice.taskandprojectmanager.dto.organization.OrganizationResponseDTO;
import com.practice.taskandprojectmanager.dto.project.ProjectRequestDTO;
import com.practice.taskandprojectmanager.dto.project.ProjectResponseDTO;
import com.practice.taskandprojectmanager.dto.task.TaskResponseDTO;
import com.practice.taskandprojectmanager.mapper.OrganizationMapper;
import com.practice.taskandprojectmanager.mapper.ProjectMapper;
import com.practice.taskandprojectmanager.mapper.TaskMapper;
import com.practice.taskandprojectmanager.model.Project;
import com.practice.taskandprojectmanager.model.ProjectType;
import com.practice.taskandprojectmanager.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;


@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService service;

    public ProjectController(ProjectService service)
    {
        this.service=service;
    }


    @PostMapping("/{organizationID}")
    public ResponseEntity<ProjectResponseDTO> create(@PathVariable Long organizationID, @RequestBody ProjectRequestDTO dto)
    {
        Project project=this.service.add(ProjectMapper.toEntity(dto),organizationID);

        return ResponseEntity.status(HttpStatus.CREATED).body(ProjectMapper.toDTO(project));
    }

    @PatchMapping("/title/{id}")
    public ResponseEntity<ProjectResponseDTO> updateTitle(@PathVariable Long id, @RequestBody ProjectRequestDTO dto)
    {
        Project project=this.service.updateTitle(id,dto.getTitle());

        return ResponseEntity.status(HttpStatus.OK).body(ProjectMapper.toDTO(project));
    }

    @PatchMapping("/description/{id}")
    public ResponseEntity<ProjectResponseDTO> updateDescription(@PathVariable Long id, @RequestBody ProjectRequestDTO dto)
    {
        Project project=this.service.updateDescription(id,dto.getDescription());

        return ResponseEntity.status(HttpStatus.OK).body(ProjectMapper.toDTO(project));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> update(@PathVariable Long id, @RequestBody ProjectRequestDTO dto)
    {
        Project project=this.service.update(id,dto.getTitle(),dto.getDescription());

        return ResponseEntity.status(HttpStatus.OK).body(ProjectMapper.toDTO(project));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> readById(@PathVariable Long id)
    {
        return ResponseEntity.status(HttpStatus.OK).body(ProjectMapper.toDTO(this.service.getById(id)));
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponseDTO>> readAll()
    {
        return ResponseEntity.status(HttpStatus.OK).body(ProjectMapper.toDTOList(this.service.getAll()));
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

    @GetMapping("/title")
    public ResponseEntity<List<ProjectResponseDTO>> readByTitle(@RequestParam String title)
    {
        return ResponseEntity.status(HttpStatus.OK).body(ProjectMapper.toDTOList(this.service.getByTitle(title)));
    }

    @GetMapping("/contain")
    public ResponseEntity<List<ProjectResponseDTO>> readByTitleContaining(@RequestParam String keyword)
    {
        return ResponseEntity.status(HttpStatus.OK).body(ProjectMapper.toDTOList(this.service.getByTitleContaining(keyword)));
    }

    @GetMapping("/type")
    public ResponseEntity<List<ProjectResponseDTO>> readByType(@RequestParam ProjectType type)
    {
        return ResponseEntity.status(HttpStatus.OK).body(ProjectMapper.toDTOList(this.service.getByType(type)));
    }

    @GetMapping("/organization/{organizationID}")
    public ResponseEntity<List<ProjectResponseDTO>> readByTypeAndOrganizationId(@RequestParam ProjectType type, @PathVariable Long organizationID)
    {
        return ResponseEntity.status(HttpStatus.OK).body(ProjectMapper.toDTOList(this.service.getByTypeAndOrganizationId(type,organizationID)));
    }

    @GetMapping("/before")
    public ResponseEntity<List<ProjectResponseDTO>> readByCreatedBefore(@RequestParam String date)
    {
        return ResponseEntity.status(HttpStatus.OK).body(ProjectMapper.toDTOList(this.service.getByCreatedBefore(LocalDateTime.parse(date))));
    }

    @GetMapping("/after")
    public ResponseEntity<List<ProjectResponseDTO>> readByCreatedAfter(@RequestParam String date)
    {
        return ResponseEntity.status(HttpStatus.OK).body(ProjectMapper.toDTOList(this.service.getByCreatedAfter(LocalDateTime.parse(date))));
    }

    @GetMapping("/search")
    public ResponseEntity<List<ProjectResponseDTO>> search(@RequestParam(required=false) Long id, @RequestParam(required=false) String title, @RequestParam(required=false) ProjectType type)
    {
        return ResponseEntity.status(HttpStatus.OK).body(ProjectMapper.toDTOList(this.service.search(id,title,type)));
    }
}