package com.practice.taskandprojectmanager.service;

import com.practice.taskandprojectmanager.exception.*;
import com.practice.taskandprojectmanager.model.Employee;
import com.practice.taskandprojectmanager.model.Organization;
import com.practice.taskandprojectmanager.model.Project;
import com.practice.taskandprojectmanager.repository.EmployeeRepository;
import com.practice.taskandprojectmanager.repository.OrganizationRepository;
import com.practice.taskandprojectmanager.repository.ProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Service
public class OrganizationService {

    private final OrganizationRepository organizationRepository;

    private final EmployeeRepository employeeRepository;

    private final ProjectRepository projectRepository;

    public OrganizationService(OrganizationRepository organizationRepository, EmployeeRepository employeeRepository, ProjectRepository projectRepository)
    {
        this.organizationRepository=organizationRepository;
        this.employeeRepository=employeeRepository;
        this.projectRepository=projectRepository;
    }


    @Transactional
    public Organization add(Organization organization)
    {
        if(organization.getName()==null || organization.getName().trim().isEmpty()) throw new InvalidEntityException("Invalid organization name.");

        if(organization.getLocation()==null || organization.getLocation().trim().isEmpty()) throw new InvalidEntityException("Invalid organization location.");

        if(this.organizationRepository.findByNameIgnoreCase(organization.getName().trim()).isPresent()) throw new DuplicateEntityException("Organization with this name already exists.");

        organization.setName(organization.getName().trim());

        organization.setLocation(organization.getLocation().trim());

        return this.organizationRepository.save(organization);
    }

    @Transactional
    public Organization updateName(Long id, String name)
    {
        Organization organization=this.organizationRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Organization does not exist."));

        if(name==null || name.trim().isEmpty()) throw new InvalidEntityException("Invalid organization name.");

        Optional<Organization> exists=this.organizationRepository.findByNameIgnoreCase(name.trim());

        if(exists.isPresent() && !exists.get().getId().equals(id)) throw new DuplicateEntityException("Organization name must be unique.");

        organization.setName(name.trim());

        return this.organizationRepository.save(organization);
    }

    @Transactional
    public Organization updateLocation(Long id, String location)
    {
        Organization organization=this.organizationRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Organization does not exist."));

        if(location==null || location.trim().isEmpty()) throw new InvalidEntityException("Invalid organization location.");

        organization.setLocation(location.trim());

        return this.organizationRepository.save(organization);
    }

    @Transactional
    public Organization update(Long id, String name, String location)
    {
        Organization organization=this.organizationRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Organization does not exist."));

        if(name==null || name.trim().isEmpty()) throw new InvalidEntityException("Invalid organization name.");

        if(location==null || location.trim().isEmpty()) throw new InvalidEntityException("Invalid organization location.");

        Optional<Organization> exists=this.organizationRepository.findByNameIgnoreCase(name.trim());

        if(exists.isPresent() && !exists.get().getId().equals(id)) throw new DuplicateEntityException("Organization name must be unique.");

        organization.setName(name.trim());

        organization.setLocation(location.trim());

        return this.organizationRepository.save(organization);
    }

    public Organization getById(Long id)
    {
        return this.organizationRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Organization does not exist."));
    }

    public List<Organization> getAll()
    {
        return this.organizationRepository.findAll();
    }

    @Transactional
    public void removeById(Long id)
    {
        Organization organization=this.organizationRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Organization does not exist."));

        if(this.employeeRepository.existsByOrganizationId(id)) throw new OrganizationNotEmptyException("Organization has employees.");

        this.organizationRepository.delete(organization);
    }

    public long count()
    {
        return this.organizationRepository.count();
    }

    public List<Employee> getEmployees(Long organizationID)
    {
        if(this.organizationRepository.findById(organizationID).isEmpty()) throw new EntityNotFoundException("Organization does not exist.");

        return this.employeeRepository.findByOrganizationId(organizationID);
    }

    public List<Project> getProjects(Long organizationID)
    {
        if(this.organizationRepository.findById(organizationID).isEmpty()) throw new EntityNotFoundException("Organization does not exist.");

        return this.projectRepository.findByOrganizationId(organizationID);
    }

    public Organization getByName(String name)
    {
        return this.organizationRepository.findByNameIgnoreCase(name.trim()).orElseThrow(()->new EntityNotFoundException("Organization does not exist."));
    }

    public List<Organization> getByLocation(String location)
    {
        if(location==null || location.trim().isEmpty()) throw new InvalidSearchParameterException("Invalid location.");

        return this.organizationRepository.findByLocationIgnoreCase(location.trim());
    }

    public List<Organization> getByNameContaining(String keyword)
    {
        if(keyword==null || keyword.trim().isEmpty()) throw new InvalidSearchParameterException("Invalid search keyword.");

        return this.organizationRepository.findByNameContainingIgnoreCase(keyword.trim());
    }

    public List<Organization> getByEstablishedBefore(LocalDateTime date)
    {
        if(date==null) throw new InvalidSearchParameterException("Invalid date.");

        return this.organizationRepository.findByEstablishedBefore(date);
    }

    public List<Organization> getByEstablishedAfter(LocalDateTime date)
    {
        if(date==null) throw new InvalidSearchParameterException("Invalid date.");

        return this.organizationRepository.findByEstablishedAfter(date);
    }

    public List<Organization> search(Long id, String name, String location)
    {
        List<Organization> organizations=this.organizationRepository.findAll();

        if(id!=null) organizations=organizations.stream().filter(organization->organization.getId().equals(id)).toList();

        if(name!=null) organizations=organizations.stream().filter(organization->organization.getName().equalsIgnoreCase(name)).toList();

        if(location!=null) organizations=organizations.stream().filter(organization->organization.getLocation().equalsIgnoreCase(location)).toList();

        return organizations;
    }
}