package com.example.todoList.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.todoList.ToDoService.ToDoService;
import com.example.todoList.model.ToDo;


@Controller
public class ToDoController {
    @Autowired
    private ToDoService service;
    
    @GetMapping("/","viewToDoList")
    public String viewAllToDoItems(Model model, @ModelAttribute("message") String message){
       model.addAttribute("list", service.getAllToDoItems());
       model.addAttribute("msg", message);
       return "ViewToDoList";
    }

    @PostMapping("/updateToDoStatus/{id}")
    public String updateToDoStatus(@PathVariable Long id, RedirectAttributes redirectAttributes){
        if(service.updateStatus(id)){
            redirectAttributes.addFlashAttribute("message", "Status updated successfully");
            return "redirect:/viewToDoList";
        }
        redirectAttributes.addFlashAttribute("message", "Error updating status");
        return "redirect:/viewToDoList";

    }

    @GetMapping("/addToDoItem")
    public String addToDoItem(Model model){
        model.addAttribute("todo", new ToDo());
        return "AddToDoItem";
    }

    @PostMapping("/saveToDoItem")
    public String saveToDoItem(ToDo todo, RedirectAttributes redirectAttributes){
        if(service.saveOrUpdateToDoItem(todo)){
            redirectAttributes.addFlashAttribute("message","ToDo item added successfully");
            return "redirect:/viewToDoList";
        }
            redirectAttributes.addFlashAttribute("message", "ToDo item could not be added");
            return "redirect:/addToDoItem";
    }

    @GetMapping("/editToDoItem/{id}")
    public String editToDoItem(@PathVariable Long id, Model model){
        model.addAttribute("todo", service.getToDoItemById(id));
        return "EditToDoItem";
    
    }

    @PostMapping("/editSaveToDoItem")
    public String editSaveToDoItem(ToDo todo, RedirectAttributes redirectAttributes){
        if(service.saveOrUpdateToDoItem(todo)){
            redirectAttributes.addFlashAttribute("message","ToDo item updated successfully");
            return "redirect:/viewToDoList";
        }
            redirectAttributes.addFlashAttribute("message", "ToDo item could not be updated");
            return "redirect:/editToDoItem/"+todo.getId();
    }
    @GetMapping("/deleteToDoItem/{id}")
    public String deleteToDoItem(@PathVariable Long id, RedirectAttributes redirectAttributes){
        if(service.deleteToDoItem(id)){
            redirectAttributes.addFlashAttribute("message", "ToDo item deleted successfully");
            return "redirect:/viewToDoList";
        }
        redirectAttributes.addFlashAttribute("message", "Error deleting ToDo item");
        return "redirect:/viewToDoList";
    }
    public String deleteToDoItem(){
        if(service.deleteToDoItem(id)){
            redirectAttributes.addFlashAttribute("message", "ToDo item deleted successfully");
            return "redirect:/viewToDoList";
        }
        redirectAttributes.addFlashAttribute("message", "Error deleting ToDo item");
        return "redirect:/viewToDoList";
    }
}
