package com.example.ToDo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ToDo.Entity.ToDotasks;

public interface ToDoRepository extends JpaRepository<ToDotasks, Long>{

    List<ToDotasks> findByCompletedTrue();

    List<ToDotasks> findByCompletedFalse();

    long countByCompletedTrue();

    long countByCompletedFalse();
}