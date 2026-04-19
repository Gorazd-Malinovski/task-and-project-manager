package com.practice.taskandprojectmanager.service;

import com.practice.taskandprojectmanager.exception.DuplicateEntityException;
import com.practice.taskandprojectmanager.exception.EntityNotFoundException;
import com.practice.taskandprojectmanager.exception.InvalidEntityException;
import com.practice.taskandprojectmanager.exception.InvalidSearchParameterException;
import com.practice.taskandprojectmanager.model.Employee;
import com.practice.taskandprojectmanager.model.Project;
import com.practice.taskandprojectmanager.model.Task;
import com.practice.taskandprojectmanager.model.TaskStatus;
import com.practice.taskandprojectmanager.repository.EmployeeRepository;
import com.practice.taskandprojectmanager.repository.ProjectRepository;
import com.practice.taskandprojectmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class TaskService {

    private final TaskRepository taskRepository;

    private final EmployeeRepository employeeRepository;

    private final ProjectRepository projectRepository;

    public TaskService(TaskRepository taskRepository, EmployeeRepository employeeRepository, ProjectRepository projectRepository)
    {
        this.taskRepository=taskRepository;
        this.employeeRepository=employeeRepository;
        this.projectRepository=projectRepository;
    }


    @Transactional
    public Task add(Task task, Long employeeID, Long projectID)
    {
        if(task.getTitle()==null || task.getTitle().trim().isEmpty()) throw new InvalidEntityException("Invalid task title.");

        if(taskRepository.existsByTitleAndProjectId(task.getTitle().trim(),projectID)) throw new DuplicateEntityException("Task already exists in the project.");

        Employee employee=this.employeeRepository.findById(employeeID).orElseThrow(()->new EntityNotFoundException("Employee does not exist."));

        Project project=this.projectRepository.findById(projectID).orElseThrow(()->new EntityNotFoundException("Project does not exist."));

        if(!employee.getOrganization().getId().equals(project.getOrganization().getId())) throw new InvalidEntityException("Employee and project must belong to the same organization.");

        task.setTitle(task.getTitle().trim());

        task.setStatus(TaskStatus.TODO);

        employee.addTask(task);

        project.addTask(task);

        return this.taskRepository.save(task);
    }

    @Transactional
    public Task updateTitle(Long id, String title)
    {
        Task task=this.taskRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Task does not exist."));

        if(title==null || title.trim().isEmpty()) throw new InvalidEntityException("Invalid task title.");

        if(this.taskRepository.existsByTitleAndProjectId(title.trim(),task.getProject().getId())) throw new DuplicateEntityException("Task already exists in the project.");

        task.setTitle(title.trim());

        return this.taskRepository.save(task);
    }

    @Transactional
    public Task updateStatus(Long id, TaskStatus status)
    {
        Task task=this.taskRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Task does not exist."));

        if(status==null) throw new InvalidEntityException("Invalid task status");

        task.setStatus(status);

        return this.taskRepository.save(task);
    }

    @Transactional
    public Task update(Long id, String title, TaskStatus status)
    {
        Task task=this.taskRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Task does not exist."));

        if(title==null || title.trim().isEmpty()) throw new InvalidEntityException("Invalid task title.");

        if(status==null) throw new InvalidEntityException("Invalid task status");

        if(this.taskRepository.existsByTitleAndProjectId(title.trim(),task.getProject().getId())) throw new DuplicateEntityException("Task already exists in the project.");

        task.setTitle(title.trim());

        task.setStatus(status);

        return this.taskRepository.save(task);
    }

    public Task getById(Long id)
    {
        return this.taskRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Task does not exist."));
    }

    public List<Task> getAll()
    {
        return this.taskRepository.findAll();
    }

    @Transactional
    public void removeById(Long id)
    {
        Task task=this.taskRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Task does not exist."));

        task.getEmployee().removeTask(task);
        task.getProject().removeTask(task);

        this.taskRepository.delete(task);
    }

    public long count()
    {
        return this.taskRepository.count();
    }

    public Employee getEmployee(Long taskID)
    {
        if(this.taskRepository.findById(taskID).isEmpty()) throw new EntityNotFoundException("Task does not exist.");

        return this.employeeRepository.findEmployeeByTasksId(taskID);
    }

    public Project getProject(Long taskID)
    {
        if(this.taskRepository.findById(taskID).isEmpty()) throw new EntityNotFoundException("Task does not exist.");

        return this.projectRepository.findProjectByTasksId(taskID);
    }

    public List<Task> getByTitle(String title)
    {
        if(title==null || title.trim().isEmpty()) throw new InvalidSearchParameterException("Invalid title.");

        return this.taskRepository.findByTitleIgnoreCase(title.trim());
    }

    public List<Task> getByTitleContaining(String keyword)
    {
        if(keyword==null || keyword.trim().isEmpty()) throw new InvalidSearchParameterException("Invalid search keyword.");

        return this.taskRepository.findByTitleContainingIgnoreCase(keyword.trim());
    }

    public List<Task> getByStatus(TaskStatus status)
    {
        if(status==null) throw new InvalidSearchParameterException("Invalid status.");

        return this.taskRepository.findByStatus(status);
    }

    public List<Task> getByAssignedBefore(LocalDateTime date)
    {
        if(date==null) throw new InvalidSearchParameterException("Invalid date.");

        return this.taskRepository.findByAssignedBefore(date);
    }

    public List<Task> getByAssignedAfter(LocalDateTime date)
    {
        if(date==null) throw new InvalidSearchParameterException("Invalid date.");

        return this.taskRepository.findByAssignedAfter(date);
    }

    public List<Task> getByEmployeeIdAndProjectId(Long employeeID, Long projectID)
    {
        if(this.employeeRepository.findById(employeeID).isEmpty()) throw new InvalidEntityException("Employee does not exist.");

        if(this.projectRepository.findById(projectID).isEmpty()) throw new InvalidEntityException("Project does not exist.");

        return this.taskRepository.findByEmployeeIdAndProjectId(employeeID,projectID);
    }

    public List<Task> getByStatusAndEmployeeId(TaskStatus status, Long employeeID)
    {
        if(status==null) throw new InvalidSearchParameterException("Invalid status.");

        if(this.employeeRepository.findById(employeeID).isEmpty()) throw new InvalidEntityException("Employee does not exist.");

        return this.taskRepository.findByStatusAndEmployeeId(status,employeeID);
    }

    public List<Task> getByStatusAndProjectId(TaskStatus status, Long projectID)
    {
        if(status==null) throw new InvalidSearchParameterException("Invalid status.");

        if(this.projectRepository.findById(projectID).isEmpty()) throw new InvalidEntityException("Project does not exist.");

        return this.taskRepository.findByStatusAndProjectId(status,projectID);
    }
}