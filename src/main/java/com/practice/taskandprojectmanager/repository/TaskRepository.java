package com.practice.taskandprojectmanager.repository;

import com.practice.taskandprojectmanager.model.Task;
import com.practice.taskandprojectmanager.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task,Long> {

    List<Task> findByTitleIgnoreCase(String title);

    List<Task> findByTitleContainingIgnoreCase(String keyword);

    List<Task> findByStatus(TaskStatus status);

    List<Task> findByAssignedBefore(LocalDateTime date);

    List<Task> findByAssignedAfter(LocalDateTime date);

    List<Task> findByEmployeeId(Long employeeID);

    List<Task> findByProjectId(Long projectID);

    List<Task> findByEmployeeIdAndProjectId(Long employeeID, Long projectID);

    List<Task> findByStatusAndEmployeeId(TaskStatus status, Long employeeID);

    List<Task> findByStatusAndProjectId(TaskStatus status, Long projectID);

    boolean existsByTitleAndProjectId(String title, Long projectID);
}