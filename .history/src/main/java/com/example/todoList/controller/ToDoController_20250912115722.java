package com.example.todoList.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class ToDoController {
    @Autowired
    private ToDoService service;
    
}
