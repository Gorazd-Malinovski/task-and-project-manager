package com.practice.taskandprojectmanager.repository;

import com.practice.taskandprojectmanager.model.Project;
import com.practice.taskandprojectmanager.model.ProjectType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project,Long> {

    List<Project> findByTitleIgnoreCase(String title);

    List<Project> findByTitleContainingIgnoreCase(String keyword);

    List<Project> findByType(ProjectType type);

    List<Project> findByTypeAndOrganizationId(ProjectType type, Long organizationID);

    List<Project> findByCreatedBefore(LocalDateTime time);

    List<Project> findByCreatedAfter(LocalDateTime time);

    List<Project> findByOrganizationId(Long organizationID);

    Project findProjectByTasksId(Long taskID);

    boolean existsByTitleAndOrganizationId(String title, Long id);
}