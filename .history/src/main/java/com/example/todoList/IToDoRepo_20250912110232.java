package com.example.todoList;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IToDoRepo extends JpaRepository<ToDo, Long> {

}
