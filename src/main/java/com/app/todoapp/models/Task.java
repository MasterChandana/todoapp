package com.app.todoapp.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data  //@Data (from Lombok) is a shortcut annotation that auto-generates getters, setters, toString(), equals(), hashCode(), and a constructor for required fields — reducing boilerplate in simple Java classes. It’s ideal for POJOs or DTOs.

public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String title;
    private boolean completed;
}
