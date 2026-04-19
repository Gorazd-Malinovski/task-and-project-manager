package com.practice.taskandprojectmanager.service;

import com.practice.taskandprojectmanager.exception.DuplicateEntityException;
import com.practice.taskandprojectmanager.exception.EntityNotFoundException;
import com.practice.taskandprojectmanager.exception.InvalidEntityException;
import com.practice.taskandprojectmanager.exception.InvalidSearchParameterException;
import com.practice.taskandprojectmanager.model.Organization;
import com.practice.taskandprojectmanager.model.Project;
import com.practice.taskandprojectmanager.model.ProjectType;
import com.practice.taskandprojectmanager.model.Task;
import com.practice.taskandprojectmanager.repository.OrganizationRepository;
import com.practice.taskandprojectmanager.repository.ProjectRepository;
import com.practice.taskandprojectmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    private final OrganizationRepository organizationRepository;

    private final TaskRepository taskRepository;

    public ProjectService(ProjectRepository projectRepository, OrganizationRepository organizationRepository, TaskRepository taskRepository)
    {
        this.projectRepository=projectRepository;
        this.organizationRepository=organizationRepository;
        this.taskRepository=taskRepository;
    }


    @Transactional
    public Project add(Project project, Long organizationID)
    {
        if(project.getTitle()==null || project.getTitle().trim().isEmpty()) throw new InvalidEntityException("Invalid project title.");

        if(project.getDescription()==null || project.getDescription().trim().isEmpty()) throw new InvalidEntityException("Invalid project description.");

        if(this.projectRepository.existsByTitleAndOrganizationId(project.getTitle().trim(),organizationID)) throw new DuplicateEntityException("Project already exists in the organization.");

        Organization organization=this.organizationRepository.findById(organizationID).orElseThrow(()->new EntityNotFoundException("Organization does not exist."));

        project.setTitle(project.getTitle().trim());

        project.setDescription(project.getDescription().trim());

        organization.addProject(project);

        return this.projectRepository.save(project);
    }

    @Transactional
    public Project updateTitle(Long id, String title)
    {
        Project project=this.projectRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Project does not exist."));

        if(title==null || title.trim().isEmpty()) throw new InvalidEntityException("Invalid project title.");

        if(this.projectRepository.existsByTitleAndOrganizationId(title.trim(),project.getOrganization().getId())) throw new DuplicateEntityException("Project already exists in the organization.");

        project.setTitle(title.trim());

        return this.projectRepository.save(project);
    }

    @Transactional
    public Project updateDescription(Long id, String description)
    {
        Project project=this.projectRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Project does not exist."));

        if(description==null || description.trim().isEmpty()) throw new InvalidEntityException("Invalid project description.");

        project.setDescription(description.trim());

        return this.projectRepository.save(project);
    }

    @Transactional
    public Project update(Long id, String title, String description)
    {
        Project project=this.projectRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Project does not exist."));

        if(title==null || title.trim().isEmpty()) throw new InvalidEntityException("Invalid project title.");

        if(description==null || description.trim().isEmpty()) throw new InvalidEntityException("Invalid project description.");

        if(this.projectRepository.existsByTitleAndOrganizationId(title.trim(),project.getOrganization().getId())) throw new DuplicateEntityException("Project already exists in the organization.");

        project.setTitle(title.trim());

        project.setDescription(description.trim());

        return this.projectRepository.save(project);
    }

    public Project getById(Long id)
    {
        return this.projectRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Project does not exist."));
    }

    public List<Project> getAll()
    {
        return this.projectRepository.findAll();
    }

    @Transactional
    public void removeById(Long id)
    {
        Project project=this.projectRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Project does not exist."));

        project.getOrganization().removeProject(project);

        this.projectRepository.delete(project);
    }

    public long count()
    {
        return this.projectRepository.count();
    }

    public Organization getOrganization(Long projectID)
    {
        if(this.projectRepository.findById(projectID).isEmpty()) throw new EntityNotFoundException("Project does not exist.");

        return this.organizationRepository.findOrganizationByProjectsId(projectID);
    }

    public List<Task> getTasks(Long projectID)
    {
        if(this.projectRepository.findById(projectID).isEmpty()) throw new EntityNotFoundException("Project does not exist.");

        return this.taskRepository.findByProjectId(projectID);
    }

    public List<Project> getByTitle(String title)
    {
        if(title==null || title.trim().isEmpty()) throw new InvalidSearchParameterException("Invalid title.");

        return this.projectRepository.findByTitleIgnoreCase(title.trim());
    }

    public List<Project> getByTitleContaining(String keyword)
    {
        if(keyword==null || keyword.trim().isEmpty()) throw new InvalidSearchParameterException("Invalid search keyword.");

        return this.projectRepository.findByTitleContainingIgnoreCase(keyword.trim());
    }

    public List<Project> getByType(ProjectType type)
    {
        if(type==null) throw new InvalidSearchParameterException("Invalid type.");

        return this.projectRepository.findByType(type);
    }

    public List<Project> getByTypeAndOrganizationId(ProjectType type, Long organizationID)
    {
        if(type==null) throw new InvalidSearchParameterException("Invalid type.");

        return this.projectRepository.findByTypeAndOrganizationId(type,organizationID);
    }

    public List<Project> getByCreatedBefore(LocalDateTime date)
    {
        if(date==null) throw new InvalidSearchParameterException("Invalid date.");

        return this.projectRepository.findByCreatedBefore(date);
    }

    public List<Project> getByCreatedAfter(LocalDateTime date)
    {
        if(date==null) throw new InvalidSearchParameterException("Invalid date.");

        return this.projectRepository.findByCreatedAfter(date);
    }

    public List<Project> search(Long id, String title, ProjectType type)
    {
        List<Project> projects=this.projectRepository.findAll();

        if(id!=null) projects=projects.stream().filter(project->project.getId().equals(id)).toList();

        if(title!=null) projects=projects.stream().filter(project->project.getTitle().equalsIgnoreCase(title)).toList();

        if(type!=null) projects=projects.stream().filter(project->project.getType().equals(type)).toList();

        return projects;
    }
}