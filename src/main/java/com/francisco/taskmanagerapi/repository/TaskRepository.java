package com.francisco.taskmanagerapi.repository;
import com.francisco.taskmanagerapi.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByCompleted(boolean completed);
    // filtro por estado
    // completed = true   → tareas completadas
    //completed = false  → tareas pendientes

}