package com.practice.taskandprojectmanager.repository;

import com.practice.taskandprojectmanager.model.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrganizationRepository extends JpaRepository<Organization,Long> {

    Optional<Organization> findByNameIgnoreCase(String name);

    List<Organization> findByLocationIgnoreCase(String location);

    List<Organization> findByNameContainingIgnoreCase(String keyword);

    List<Organization> findByEstablishedBefore(LocalDateTime date);

    List<Organization> findByEstablishedAfter(LocalDateTime date);

    Organization findOrganizationByEmployeesId(Long employeeID);

    Organization findOrganizationByProjectsId(Long projectID);
}