package com.cybersoft.demospringjpa09.entity;

import jakarta.persistence.*;

import java.util.List;

@Table(name = "roles")
@Entity(name = "Erole")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;
    private String name;

    @OneToMany(mappedBy = "role")
    private java.util.List<User> users;

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
