package com.practice.taskandprojectmanager.mapper;

import com.practice.taskandprojectmanager.dto.project.ProjectRequestDTO;
import com.practice.taskandprojectmanager.dto.project.ProjectResponseDTO;
import com.practice.taskandprojectmanager.model.Project;

import java.util.List;

public class ProjectMapper {

    public static Project toEntity(ProjectRequestDTO dto)
    {
        Project project=new Project();

        project.setTitle(dto.getTitle());

        project.setDescription(dto.getDescription());

        project.setType(dto.getType());

        return project;
    }

    public static ProjectResponseDTO toDTO(Project project)
    {
        ProjectResponseDTO dto=new ProjectResponseDTO();

        dto.setId(project.getId());

        dto.setTitle(project.getTitle());

        dto.setDescription(project.getDescription());

        dto.setType(project.getType());

        return dto;
    }

    public static List<ProjectResponseDTO> toDTOList(List<Project> projects)
    {
        return projects.stream().map(ProjectMapper::toDTO).toList();
    }
}