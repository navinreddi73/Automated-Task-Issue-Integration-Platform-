package com.dev.project.dev.project;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dev.project.dev.project.TaskDTO;
import com.dev.project.dev.project.Task;
import com.dev.project.dev.project.TaskStatus;
import com.dev.project.dev.project.TaskRepository;
import java.util.stream.Collectors;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {


    @Autowired
    private TaskRepository taskRepo;


    public TaskDTO createTask(TaskDTO dto) {

        Task task = new Task();

        task.setTaskTitle(dto.getTaskTitle());
        task.setTaskDescription(dto.getTaskDescriptions());
        task.setAssignedToEmail(dto.getAssignedToEmail());
        task.setAssignedAt(LocalDateTime.now());
        task.setDueDate(dto.getDueDate());
        task.setPriority(dto.getPriority());
        task.setTaskStatus(dto.getTaskStatus());

        taskRepo.save(task);

        return toDTO(task);

    }

    public List<TaskDTO>getAllTasks(){

        return taskRepo.findAll().stream().map(this:: toDTO).collect(Collectors.toList());
    }

    public List<TaskDTO>getTaskByUser(String assignedToEmail){

        return taskRepo.findByAssignedToEmail(assignedToEmail).stream().map(this::toDTO).collect(Collectors.toList());
    }


    public TaskDTO updateTaskStatus(Long id,TaskStatus taskStatus) {
        Task task = taskRepo.findById(id).orElseThrow(()-> new RuntimeException("Task not found"));
        task.setTaskStatus(taskStatus);
        taskRepo.save(task);
        return toDTO(task);
    }


    private TaskDTO toDTO(Task task) {

        TaskDTO dto= new TaskDTO();

        dto.setTaskTitle(task.getTaskTitle());
        dto.setTaskDescriptions(task.getTaskDescription());
        dto.setAssignedToEmail(task.getAssignedToEmail());
        dto.setAssignedAt(LocalDateTime.now());
        dto.setDueDate(task.getDueDate());
        dto.setPriority(task.getPriority());
        dto.setTaskStatus(task.getTaskStatus());

        return dto;
    }
}

