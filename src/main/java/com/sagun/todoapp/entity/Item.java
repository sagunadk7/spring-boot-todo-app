package com.sagun.todoapp.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;

import java.time.Instant;

@Entity
@Table(name="items")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long ItemId;

    @Column(nullable = false)
    public String title;
    @Column(nullable = false)
    public String description;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="user_id",nullable = false,updatable = false)
    public User user;
    public Item(){};

    @CreatedDate
    @Column(nullable = false,updatable = false)
    public Instant createdAt;

    @CreatedDate
    @Column(nullable = false)
    public Instant updatedAt;

}
