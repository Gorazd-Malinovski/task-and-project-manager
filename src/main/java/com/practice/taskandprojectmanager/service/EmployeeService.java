package com.practice.taskandprojectmanager.service;

import com.practice.taskandprojectmanager.exception.DuplicateEntityException;
import com.practice.taskandprojectmanager.exception.EntityNotFoundException;
import com.practice.taskandprojectmanager.exception.InvalidEntityException;
import com.practice.taskandprojectmanager.exception.InvalidSearchParameterException;
import com.practice.taskandprojectmanager.model.Employee;
import com.practice.taskandprojectmanager.model.Organization;
import com.practice.taskandprojectmanager.model.Task;
import com.practice.taskandprojectmanager.repository.EmployeeRepository;
import com.practice.taskandprojectmanager.repository.OrganizationRepository;
import com.practice.taskandprojectmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    private final OrganizationRepository organizationRepository;

    private final TaskRepository taskRepository;

    public EmployeeService(EmployeeRepository employeeRepository, OrganizationRepository organizationRepository, TaskRepository taskRepository)
    {
        this.employeeRepository=employeeRepository;
        this.organizationRepository=organizationRepository;
        this.taskRepository=taskRepository;
    }


    @Transactional
    public Employee add(Employee employee, Long organizationID)
    {
        if(employee.getFirstName()==null || employee.getFirstName().trim().isEmpty()) throw new InvalidEntityException("Invalid employee first name.");

        if(employee.getLastName()==null || employee.getLastName().trim().isEmpty()) throw new InvalidEntityException("Invalid employee last name.");

        if(employee.getEmail()==null || employee.getEmail().trim().isEmpty()) throw new InvalidEntityException("Invalid employee email.");

        if(employee.getPosition()==null || employee.getPosition().trim().isEmpty()) throw new InvalidEntityException("Invalid employee position.");

        if(this.employeeRepository.findByEmailIgnoreCase(employee.getEmail().trim()).isPresent()) throw new DuplicateEntityException("Employee with this email already exists.");

        Organization organization=this.organizationRepository.findById(organizationID).orElseThrow(()->new EntityNotFoundException("Organization does not exist."));

        employee.setFirstName(employee.getFirstName().trim());

        employee.setLastName(employee.getLastName().trim());

        employee.setEmail(employee.getEmail().trim());

        organization.addEmployee(employee);

        return this.employeeRepository.save(employee);
    }

    @Transactional
    public Employee updateFirstName(Long id, String firstName)
    {
        Employee employee=this.employeeRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Employee does not exist."));

        if(firstName==null || firstName.trim().isEmpty()) throw new InvalidEntityException("Invalid employee first name.");

        employee.setFirstName(firstName.trim());

        return this.employeeRepository.save(employee);
    }

    @Transactional
    public Employee updateLastName(Long id, String lastName)
    {
        Employee employee=this.employeeRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Employee does not exist."));

        if(lastName==null || lastName.trim().isEmpty()) throw new InvalidEntityException("Invalid employee last name.");

        employee.setLastName(lastName.trim());

        return this.employeeRepository.save(employee);
    }

    @Transactional
    public Employee updateEmail(Long id, String email)
    {
        Employee employee=this.employeeRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Employee does not exist."));

        if(email==null || email.trim().isEmpty()) throw new InvalidEntityException("Invalid employee email.");

        Optional<Employee> exists=this.employeeRepository.findByEmailIgnoreCase(email.trim());

        if(exists.isPresent() && !exists.get().getId().equals(id)) throw new DuplicateEntityException("Employee email must be unique.");

        employee.setEmail(email.trim());

        return this.employeeRepository.save(employee);
    }

    @Transactional
    public Employee update(Long id, String firstName, String lastName, String email)
    {
        Employee employee=this.employeeRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Employee does not exist."));

        if(firstName==null || firstName.trim().isEmpty()) throw new InvalidEntityException("Invalid employee first name.");

        if(lastName==null || lastName.trim().isEmpty()) throw new InvalidEntityException("Invalid employee last name.");

        if(email==null || email.trim().isEmpty()) throw new InvalidEntityException("Invalid employee email.");

        Optional<Employee> exists=this.employeeRepository.findByEmailIgnoreCase(email.trim());

        if(exists.isPresent() && !exists.get().getId().equals(id)) throw new DuplicateEntityException("Employee email must be unique.");

        employee.setFirstName(firstName.trim());

        employee.setLastName(lastName.trim());

        employee.setEmail(email.trim());

        return this.employeeRepository.save(employee);
    }

    public Employee getById(Long id)
    {
        return this.employeeRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Employee does not exist."));
    }

    public List<Employee> getAll()
    {
        return this.employeeRepository.findAll();
    }

    @Transactional
    public void removeById(Long id)
    {
        Employee employee=this.employeeRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Employee does not exist."));

        employee.getOrganization().removeEmployee(employee);

        this.employeeRepository.delete(employee);
    }

    public long count()
    {
        return this.employeeRepository.count();
    }

    public Organization getOrganization(Long employeeID)
    {
        if(this.employeeRepository.findById(employeeID).isEmpty()) throw new EntityNotFoundException("Employee does not exist.");

        return this.organizationRepository.findOrganizationByEmployeesId(employeeID);
    }

    public List<Task> getTasks(Long employeeID)
    {
        if(this.employeeRepository.findById(employeeID).isEmpty()) throw new EntityNotFoundException("Employee does not exist.");

        return this.taskRepository.findByEmployeeId(employeeID);
    }

    public List<Employee> getByFirstName(String firstName)
    {
        if(firstName==null || firstName.trim().isEmpty()) throw new InvalidSearchParameterException("Invalid first name.");

        return this.employeeRepository.findByFirstNameIgnoreCase(firstName.trim());
    }

    public List<Employee> getByLastName(String lastName)
    {
        if(lastName==null || lastName.trim().isEmpty()) throw new InvalidSearchParameterException("Invalid last name.");

        return this.employeeRepository.findByLastNameIgnoreCase(lastName.trim());
    }

    public Employee getByEmail(String email)
    {
        return this.employeeRepository.findByEmailIgnoreCase(email.trim()).orElseThrow(()->new EntityNotFoundException("Employee does not exist."));
    }

    public List<Employee> getByPosition(String position)
    {
        if(position==null || position.trim().isEmpty()) throw new InvalidSearchParameterException("Invalid position.");

        return this.employeeRepository.findByPositionIgnoreCase(position.trim());
    }

    public List<Employee> getByJoinedBefore(LocalDateTime date)
    {
        if(date==null) throw new InvalidSearchParameterException("Invalid date.");

        return this.employeeRepository.findByJoinedBefore(date);
    }

    public List<Employee> getByJoinedAfter(LocalDateTime date)
    {
        if(date==null) throw new InvalidSearchParameterException("Invalid date.");

        return this.employeeRepository.findByJoinedAfter(date);
    }

    public List<Employee> search(Long id, String firstName, String lastName, String email, String position)
    {
        List<Employee> employees=this.employeeRepository.findAll();

        if(id!=null) employees=employees.stream().filter(employee->employee.getId().equals(id)).toList();

        if(firstName!=null) employees=employees.stream().filter(employee->employee.getFirstName().equalsIgnoreCase(firstName)).toList();

        if(lastName!=null) employees=employees.stream().filter(employee->employee.getLastName().equalsIgnoreCase(lastName)).toList();

        if(email!=null) employees=employees.stream().filter(employee->employee.getEmail().equalsIgnoreCase(email)).toList();

        if(position!=null) employees=employees.stream().filter(employee->employee.getPosition().equalsIgnoreCase(position)).toList();

        return employees;
    }
}