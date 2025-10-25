package com.simple.user_application.repository;

import com.simple.user_application.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByTag(String tag);
    List<Task> findByPriority(String priority);
}
