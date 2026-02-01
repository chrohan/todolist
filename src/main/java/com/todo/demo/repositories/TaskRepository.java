package com.todo.demo.repositories;

import com.todo.demo.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
   public Task findByTask(String task);
   public List<Task> findByIsCompletedTrue();
   public List<Task> findByIsCompletedFalse();
   public List<Task> findAll();
   public Task findById(long id);


}
