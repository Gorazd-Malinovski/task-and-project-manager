package com.practice.taskandprojectmanager.dto.organization;

public class OrganizationRequestDTO {

    private String name;

    private String location;

    public OrganizationRequestDTO()
    {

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