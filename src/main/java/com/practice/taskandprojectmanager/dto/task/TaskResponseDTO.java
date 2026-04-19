package com.practice.taskandprojectmanager.dto.task;

import com.practice.taskandprojectmanager.model.TaskStatus;

public class TaskResponseDTO {

    private Long id;

    private String title;

    private TaskStatus status;

    private Long employeeId;

    private Long projectId;

    public TaskResponseDTO()
    {

    }

    public Long getId()
    {
        return this.id;
    }

    public void setId(Long id)
    {
        this.id=id;
    }

    public String getTitle()
    {
        return this.title;
    }

    public void setTitle(String title)
    {
        this.title=title;
    }

    public TaskStatus getStatus()
    {
        return this.status;
    }

    public void setStatus(TaskStatus status)
    {
        this.status=status;
    }

    public Long getEmployeeId()
    {
        return this.employeeId;
    }

    public void setEmployeeId(Long employeeId)
    {
        this.employeeId=employeeId;
    }

    public Long getProjectId()
    {
        return this.projectId;
    }

    public void setProjectId(Long projectId)
    {
        this.projectId=projectId;
    }
}