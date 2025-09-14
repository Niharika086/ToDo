package com.example.todoList.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.example.todoList.ToDoService.ToDoService;

@Controller
public class ToDoController {
    @Autowired
    private ToDoService service;
    
    public String viewAllToDoItems(){
        
    }

    public String updateToDoItems(){

    }

    @GetMapping
    public String addToDo(){

    }

    @PostMa
    public String saveToDoItem(){

    }
}
