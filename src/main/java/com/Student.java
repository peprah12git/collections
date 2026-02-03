package com;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Student {
    private int id;
    private String name;
    private String email;
    static int uniqueID =0;
    Set<Course> registeredCourses;


    public Student(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
Map<Integer,Student> stud = new HashMap<>();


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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
