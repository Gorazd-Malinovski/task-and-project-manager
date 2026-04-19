package com.practice.taskandprojectmanager.dto.project;

import com.practice.taskandprojectmanager.model.ProjectType;

public class ProjectResponseDTO {

    private Long id;

    private String title;

    private String description;

    private ProjectType type;

    public ProjectResponseDTO()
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