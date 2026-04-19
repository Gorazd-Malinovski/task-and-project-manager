package com.practice.taskandprojectmanager.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="employees")
public class Employee {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String firstName;

    @Column(nullable=false)
    private String lastName;

    @Column(nullable=false,unique=true)
    private String email;

    @Column(nullable=false,updatable=false)
    private String position;

    @Column(nullable=false,updatable=false)
    private LocalDateTime joined;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="organization_id",nullable=false)
    private Organization organization;

    @JsonIgnore
    @OneToMany(mappedBy="employee",fetch=FetchType.LAZY)
    private Set<Task> tasks=new HashSet<>();


    public Employee()
    {

    }

    public Employee(String firstName, String lastName, String email, String position, Organization organization)
    {
        this.firstName=firstName;
        this.lastName=lastName;
        this.email=email;
        this.position=position;
        this.organization=organization;
    }

    @PrePersist
    public void prePersist()
    {
        if(this.joined==null) this.joined=LocalDateTime.now();
    }

    public void addTask(Task task)
    {
        this.tasks.add(task);
        task.setEmployee(this);
    }

    public void removeTask(Task task)
    {
        this.tasks.remove(task);
    }

    public Long getId()
    {
        return this.id;
    }

    public String getFirstName()
    {
        return this.firstName;
    }

    public String getLastName()
    {
        return this.lastName;
    }

    public String getEmail()
    {
        return this.email;
    }

    public String getPosition()
    {
        return this.position;
    }

    public LocalDateTime getJoined()
    {
        return this.joined;
    }

    public Organization getOrganization()
    {
        return this.organization;
    }

    public Set<Task> getTasks()
    {
        return Collections.unmodifiableSet(this.tasks);
    }

    public void setFirstName(String firstName)
    {
        this.firstName=firstName;
    }

    public void setLastName(String lastName)
    {
        this.lastName=lastName;
    }

    public void setEmail(String email)
    {
        this.email=email;
    }

    public void setPosition(String position)
    {
        this.position=position;
    }

    public void setOrganization(Organization organization)
    {
        this.organization=organization;
    }
}