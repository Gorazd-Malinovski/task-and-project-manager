package com.practice.taskandprojectmanager.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="organizations")
public class Organization {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String name;

    @Column(nullable=false)
    private String location;

    @Column(nullable=false,updatable=false)
    private LocalDateTime established;

    @JsonIgnore
    @OneToMany(mappedBy="organization",fetch=FetchType.LAZY)
    private Set<Employee> employees=new HashSet<>();

    @JsonIgnore
    @OneToMany(mappedBy="organization",fetch=FetchType.LAZY)
    private Set<Project> projects=new HashSet<>();


    public Organization()
    {

    }

    public Organization(String name,String location)
    {
        this.name=name;
        this.location=location;
    }

    @PrePersist
    public void prePersist()
    {
        if(this.established==null) this.established=LocalDateTime.now();
    }

    public void addEmployee(Employee employee)
    {
        this.employees.add(employee);
        employee.setOrganization(this);
    }

    public void removeEmployee(Employee employee)
    {
        this.employees.remove(employee);
    }

    public void addProject(Project project)
    {
        this.projects.add(project);
        project.setOrganization(this);
    }

    public void removeProject(Project project)
    {
        this.projects.remove(project);
    }

    public Long getId()
    {
        return this.id;
    }

    public String getName()
    {
        return this.name;
    }

    public String getLocation()
    {
        return this.location;
    }

    public LocalDateTime getEstablished()
    {
        return this.established;
    }

    public Set<Employee> getEmployees()
    {
        return Collections.unmodifiableSet(this.employees);
    }

    public Set<Project> getProjects()
    {
        return Collections.unmodifiableSet(this.projects);
    }

    public void setName(String name)
    {
        this.name=name;
    }

    public void setLocation(String location)
    {
        this.location=location;
    }
}