package com.sagun.todoapp.entity;

import com.sagun.todoapp.enums.TaskPriority;
import com.sagun.todoapp.enums.TaskStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name="tasks")
@Getter
@Setter
public  class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long TaskId;

    @Column(nullable = false,length = 100)
    private  String title;

    @Column(nullable = false, length = 300)
    private  String description;

    @ManyToOne(fetch=FetchType.LAZY,optional = false)
    @JoinColumn(name="user_id",nullable = false,updatable = false)
    private  User user;

    @Column(nullable = false,updatable = false)
    private  Instant createdAt;

    @Column(nullable = false)
    private  Instant updatedAt;

    @Column(nullable = false)
    private boolean completed;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 10)
    public TaskPriority priority;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    public TaskStatus status;

    public  Task(){}

    @PrePersist
    protected void onCreate(){
        Instant now = Instant.now();
        createdAt = now;
        updatedAt  = now;
    }
    @PreUpdate
    protected void onUpdate(){
        updatedAt = Instant.now();
    }


}
