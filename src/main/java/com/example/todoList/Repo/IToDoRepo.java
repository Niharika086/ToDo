package com.example.todoList.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.todoList.model.ToDo;

public interface IToDoRepo extends JpaRepository<ToDo, Long> {

}
