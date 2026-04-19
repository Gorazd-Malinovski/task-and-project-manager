package com.practice.taskandprojectmanager.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="tasks")
public class Task {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String title;

    @Column(nullable=false)
    @Enumerated(EnumType.STRING)
    private TaskStatus status;

    @Column(nullable=false,updatable=false)
    private LocalDateTime assigned;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="employee_id",nullable=false)
    private Employee employee;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="project_id",nullable=false)
    private Project project;


    public Task()
    {

    }

    public Task(String title, TaskStatus status, Employee employee, Project project)
    {
        this.title=title;
        this.status=status;
        this.employee=employee;
        this.project=project;
    }

    @PrePersist
    public void prePersist()
    {
        if(this.assigned==null) this.assigned=LocalDateTime.now();
    }

    public Long getId()
    {
        return this.id;
    }

    public String getTitle()
    {
        return this.title;
    }

    public TaskStatus getStatus()
    {
        return this.status;
    }

    public LocalDateTime getAssigned()
    {
        return this.assigned;
    }

    public Employee getEmployee()
    {
        return this.employee;
    }

    public Project getProject()
    {
        return this.project;
    }

    public void setTitle(String title)
    {
        this.title=title;
    }

    public void setStatus(TaskStatus status)
    {
        this.status=status;
    }

    public void setEmployee(Employee employee)
    {
        this.employee=employee;
    }

    public void setProject(Project project)
    {
        this.project=project;
    }
}