package com.example.todoList.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.example.todoList.ToDoService.ToDoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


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

    @PostMapping("path")
    public String postMethodName(@RequestBody String entity) {
        //TODO: process POST request
        
        return entity;
    }
    
    public String saveToDoItem(){

    }
}
