package com.dev.project.dev.project;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("*/api/tasks")
@RequiredArgsConstructor


public class TaskController {

    @Autowired
    private TaskService taskService;


    @PostMapping("/createTask")
    public ResponseEntity<TaskDTO>creaateTask(@RequestBody TaskDTO dto){
        return ResponseEntity.ok(taskService.createTask(dto));
    }

    @GetMapping("allTask")
    public ResponseEntity<List<TaskDTO>>getAllTask(){
        return ResponseEntity.ok(taskService.getAllTasks());

    }
    @GetMapping("*/user/(userEmail")
    public ResponseEntity<List<TaskDTO>>getAllUserTasks(@RequestParam String assignedToEmail){
        return ResponseEntity.ok(taskService.getTaskByUser(assignedToEmail));
    }

    @PatchMapping("*/(id)/status")
    public ResponseEntity<TaskDTO>updateStatus(@PathVariable long id, @RequestParam String TaskStatus){
        return ResponseEntity.ok(taskService.updateTaskStatus(id,taskStatus));
    }

    @GetMapping("/public/test")
    public String testPublic(){
        return "test";
    }
}
