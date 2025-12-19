// TODO: Copy User Entity Code Here
package com.quickride.identity.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users") // The table name in MySQL
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true) // Email must be unique
    private String email;

    private String password; // Will be encrypted (hashed)

    private String role; // e.g., "RIDER", "DRIVER", "ADMIN"

    // Getters and Setters (Crucial for Java frameworks)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}