package com.practice.taskandprojectmanager.mapper;

import com.practice.taskandprojectmanager.dto.task.TaskRequestDTO;
import com.practice.taskandprojectmanager.dto.task.TaskResponseDTO;
import com.practice.taskandprojectmanager.model.Task;

import java.util.List;

public class TaskMapper {

    public static Task toEntity(TaskRequestDTO dto)
    {
        Task task=new Task();

        task.setTitle(dto.getTitle());

        task.setStatus(dto.getStatus());

        return task;
    }

    public static TaskResponseDTO toDTO(Task task)
    {
        TaskResponseDTO dto=new TaskResponseDTO();

        dto.setId(task.getId());

        dto.setTitle(task.getTitle());

        dto.setStatus(task.getStatus());

        dto.setEmployeeId(task.getEmployee().getId());

        dto.setProjectId(task.getProject().getId());

        return dto;
    }

    public static List<TaskResponseDTO> toDTOList(List<Task> tasks)
    {
        return tasks.stream().map(TaskMapper::toDTO).toList();
    }
}