package com.practice.taskandprojectmanager.dto.organization;

public class OrganizationResponseDTO {

    private Long id;

    private String name;

    private String location;

    public OrganizationResponseDTO()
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

    public String getName()
    {
        return this.name;
    }

    public void setName(String name)
    {
        this.name=name;
    }

    public String getLocation()
    {
        return this.location;
    }

    public void setLocation(String location)
    {
        this.location=location;
    }
}