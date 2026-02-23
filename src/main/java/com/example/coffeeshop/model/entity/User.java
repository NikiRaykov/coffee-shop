package com.example.coffeeshop.model.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;

import java.util.Set;

@Entity
@Table(name = "users")
public class User extends BaseEntity {

    public User() {
    }

    private String username;
    private String firstName;
    private String lastName;
    private String password;
    private String email;
    private Set<Order> orders;

    @Column(nullable = false, unique = true)
    public String getUsername() {
        return username;
    }


    public String getFirstName() {
        return firstName;
    }

    @Column(nullable = false)
    public String getLastName() {
        return lastName;
    }

    @Column(nullable = false)
    public String getPassword() {
        return password;
    }

    @Email
    @Column(nullable = false, unique = true)
    public String getEmail() {
        return email;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @OneToMany(mappedBy = "employee", fetch = FetchType.EAGER)
    public Set<Order> getOrders() {
        return orders;
    }

    public void setOrders(Set<Order> orders) {
        this.orders = orders;
    }
}
