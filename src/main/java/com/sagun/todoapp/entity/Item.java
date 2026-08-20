package com.sagun.todoapp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;

import java.time.Instant;

@Entity
@Table(name="items")
@Getter
@Setter
public  class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long ItemId;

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

    public  Item(){};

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
