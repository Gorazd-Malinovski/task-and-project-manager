package com.practice.taskandprojectmanager.dto.project;

import com.practice.taskandprojectmanager.model.ProjectType;

public class ProjectRequestDTO {

    private String title;

    private String description;

    private ProjectType type;

    public ProjectRequestDTO()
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

    public String getDescription()
    {
        return this.description;
    }

    public void setDescription(String description)
    {
        this.description=description;
    }

    public ProjectType getType()
    {
        return this.type;
    }

    public void setType(ProjectType type)
    {
        this.type=type;
    }
}