package com.sagun.todoapp.service;
import com.sagun.todoapp.dto.TaskAddRequestDto;
import com.sagun.todoapp.dto.TaskAddResponseDto;
import com.sagun.todoapp.dto.TaskResponse;
import com.sagun.todoapp.dto.TaskUpdateDto;
import com.sagun.todoapp.entity.Task;
import com.sagun.todoapp.entity.User;
import com.sagun.todoapp.enums.TaskPriority;
import com.sagun.todoapp.enums.TaskStatus;
import com.sagun.todoapp.repository.TaskRepository;
import com.sagun.todoapp.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;

@Service
public class TaskService {

    private final UserRepository userRepository;
    private final TaskRepository TaskRepository;


    public TaskService(TaskRepository TaskRepository,UserRepository userRepository){
        this.TaskRepository=TaskRepository;
        this.userRepository=userRepository;
    }


    @Transactional(readOnly = true)
    public Page<TaskResponse> getAllTask(Pageable pageable ){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Object principal = authentication.getPrincipal();
        Long userId = null;
        if(principal instanceof User user){
            userId = user.getId();
        }
        if(pageable.getSort().isSorted()) {
            List<String> allowedSortField = List.of("title","status","description","createdAt");
            for (Sort.Order order : pageable.getSort()) {
                if (!allowedSortField.contains(order.getProperty())) {
                    throw new IllegalArgumentException("Invalid Sorting field"+order.getProperty());
                }
            }
        }
        Page<Task> byUserId = TaskRepository.findByUserId(userId, pageable);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneOffset.UTC);

        Page<TaskResponse> map = byUserId.map(Task -> new TaskResponse(Task.getTaskId(),Task.getTitle(), Task.getStatus(),Task.getDescription(),Task.getPriority(), Task.isCompleted(), formatter.format(Task.getCreatedAt())));
        return map;
    }

    public TaskResponse getTaskById(Long id){
        Task task = TaskRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Task not found"));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss").withZone(ZoneOffset.UTC);
        TaskResponse taskResponse = new TaskResponse(task.getTaskId(), task.getTitle(), task.getStatus(),task.getDescription(),task.getPriority(),task.isCompleted(), formatter.format(task.getUpdatedAt()));
        return  taskResponse;
    }


    public TaskAddResponseDto addTask(TaskAddRequestDto TaskDto){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Object principal = authentication.getPrincipal();
        Long userId = null;
        if(principal instanceof User user){
            userId = user.getId();
        }
         if(TaskDto!=null){
             User user = userRepository.findById(userId).orElseThrow(()->new EntityNotFoundException("User not found"));
             Task Task = new Task();
             Task.setTitle(TaskDto.title());
             Task.setUser(user);
             Task.setDescription(TaskDto.description());
             Task.setPriority(TaskDto.priority());
             Task save = TaskRepository.save(Task);
             String message = "Task Saved SuccessFully";
             DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneOffset.UTC);
             String createdAt=formatter.format(save.getCreatedAt());
             return new TaskAddResponseDto(save.getTaskId(),save.getTitle(),save.priority,save.getDescription(),message,save.isCompleted(),createdAt);
         }
         throw new IllegalArgumentException("Task must contain all the value");
    }


    public TaskResponse updateTask(TaskUpdateDto Task){
        Task Task1 = TaskRepository.findById(Task.TaskId()).orElseThrow(()-> new EntityNotFoundException("Task not found"));
        if(Task.title()!=null){
            String trimmedTitle = Task.title().trim();

            if(trimmedTitle.length() < 3 || trimmedTitle.length() > 100){
                throw new IllegalArgumentException("Title must be between 3 to 100 characters");
            }
             Task1.setTitle(trimmedTitle);
        }

        if(Task.description().length()>1000 ){
            throw new IllegalArgumentException("Description cannot exceed 2000 characters");
        }
        if(!(Task.priority() instanceof TaskPriority)){
            throw new IllegalArgumentException("invalid priority: "+Task.priority().toString());
        }
        if(Task.completed()){
            Task1.setCompleted(Task.completed());
        }

        if(Task!=null){
            Task1.setStatus(Task.status());
        }

        Task1.setPriority(Task.priority());
        Task save = TaskRepository.save(Task1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneOffset.UTC);
        return new TaskResponse(save.getTaskId(),save.getTitle(),save.getStatus(),save.getDescription(),save.priority,save.isCompleted(),formatter.format(save.getUpdatedAt()));
    }

    public void deleteTask(Long TaskId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Object principal = authentication.getPrincipal();
        Long userId = null;
        if(principal instanceof User user){
            userId = user.getId();
        }
        Task byId = TaskRepository.findById(TaskId).orElseThrow(()->new EntityNotFoundException("No Task found"));
        if(!Objects.equals(userId, byId.getUser().getId())){
            throw new RuntimeException("Something went wrong");
        }
        TaskRepository.delete(byId);
    }



}
