package com.sagun.todoapp.repository;

import com.sagun.todoapp.entity.Task;
import com.sagun.todoapp.enums.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    Page<Task> findByUserId(Long userId, Pageable pageable);
//    Page<Task> findByTaskStatus(TaskStatus status, Pageable pageable);

}
