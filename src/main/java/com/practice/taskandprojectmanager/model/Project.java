package com.practice.taskandprojectmanager.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="projects")
public class Project {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String title;

    @Column(nullable=false)
    private String description;

    @Column(nullable=false,updatable=false)
    @Enumerated(EnumType.STRING)
    private ProjectType type;

    @Column(nullable=false,updatable=false)
    private LocalDateTime created;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="organization_id",nullable=false)
    private Organization organization;

    @JsonIgnore
    @OneToMany(mappedBy="project",fetch=FetchType.LAZY)
    private Set<Task> tasks=new HashSet<>();


    public Project()
    {

    }

    public Project(String title, String description, ProjectType type, Organization organization)
    {
        this.title=title;
        this.description=description;
        this.type=type;
        this.organization=organization;
    }

    @PrePersist
    public void prePersist()
    {
        if(this.created==null) this.created=LocalDateTime.now();
    }

    public void addTask(Task task)
    {
        this.tasks.add(task);
        task.setProject(this);
    }

    public void removeTask(Task task)
    {
        this.tasks.remove(task);
    }

    public Long getId()
    {
        return this.id;
    }

    public String getTitle()
    {
        return this.title;
    }

    public String getDescription()
    {
        return this.description;
    }

    public ProjectType getType()
    {
        return this.type;
    }

    public LocalDateTime getCreated()
    {
        return this.created;
    }

    public Organization getOrganization()
    {
        return this.organization;
    }

    public Set<Task> getTasks()
    {
        return Collections.unmodifiableSet(this.tasks);
    }

    public void setTitle(String title)
    {
        this.title=title;
    }

    public void setDescription(String description)
    {
        this.description=description;
    }

    public void setType(ProjectType type)
    {
        this.type=type;
    }

    public void setOrganization(Organization organization)
    {
        this.organization=organization;
    }
}