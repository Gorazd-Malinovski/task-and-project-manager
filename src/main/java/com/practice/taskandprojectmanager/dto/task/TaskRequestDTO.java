package com.practice.taskandprojectmanager.dto.task;

import com.practice.taskandprojectmanager.model.TaskStatus;

public class TaskRequestDTO {

    private String title;

    private TaskStatus status;

    public TaskRequestDTO()
    {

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
}