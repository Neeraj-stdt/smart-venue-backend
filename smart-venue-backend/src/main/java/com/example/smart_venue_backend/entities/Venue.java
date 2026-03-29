package com.example.smart_venue_backend.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "venues")
public class Venue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private Integer capacity;

    // GETTERS
    public Long getId() { return id; }
    public String getName() { return name; }
    public Integer getCapacity() { return capacity; }

    // SETTERS (These fix the errors for v1 and v2!)
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
}