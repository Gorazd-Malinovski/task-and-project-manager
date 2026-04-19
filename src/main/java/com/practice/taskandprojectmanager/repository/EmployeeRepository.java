package com.practice.taskandprojectmanager.repository;

import com.practice.taskandprojectmanager.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {

    List<Employee> findByFirstNameIgnoreCase(String firstName);

    List<Employee> findByLastNameIgnoreCase(String lastName);

    Optional<Employee> findByEmailIgnoreCase(String email);

    List<Employee> findByPositionIgnoreCase(String position);

    List<Employee> findByJoinedBefore(LocalDateTime date);

    List<Employee> findByJoinedAfter(LocalDateTime date);

    List<Employee> findByOrganizationId(Long organizationID);

    Employee findEmployeeByTasksId(Long taskID);

    boolean existsByOrganizationId(Long organizationID);
}