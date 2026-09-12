package com.sagun.todoapp.controller;

import com.sagun.todoapp.dto.TaskAddRequestDto;
import com.sagun.todoapp.dto.TaskAddResponseDto;
import com.sagun.todoapp.dto.TaskResponse;
import com.sagun.todoapp.dto.TaskUpdateDto;
import com.sagun.todoapp.service.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/tasks")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping("/user")
    public ResponseEntity<Page<TaskResponse>> getUserTask(Pageable pageable){
        return ResponseEntity.ok(service.getAllTask(pageable));
    }

    @GetMapping("/user/{taskId}")
    public ResponseEntity<TaskResponse> getTaskById(@PathVariable Long taskId){
        return ResponseEntity.ok(service.getTaskById(taskId));
    }

    @PatchMapping("/user")
    public ResponseEntity<TaskResponse> patchTask(@RequestBody TaskUpdateDto Task){
        return ResponseEntity.ok(service.updateTask(Task));
    }


    @PostMapping("/user")
    public ResponseEntity<TaskAddResponseDto> addTask(@RequestBody TaskAddRequestDto TaskDto){
        return ResponseEntity.ok(service.addTask(TaskDto));
    }

    @DeleteMapping("/user/{TaskId}")
    public ResponseEntity<?> deleteTask (@PathVariable Long TaskId){
        service.deleteTask(TaskId);
        return ResponseEntity.ok().build();
    }

}
