package com.klu.student;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {

    @Id
    private Long id;
    private String name;
    private String branch;

    public Student() {}

    public Student(Long id, String name, String branch) {
        this.id = id;
        this.name = name;
        this.branch = branch;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getBranch() { return branch; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setBranch(String branch) { this.branch = branch; }
}