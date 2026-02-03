package com;

import java.util.HashMap;
import java.util.Map;
// Student manager

public class StudentService {
    private Map<Integer, Student> students = new HashMap<>();

    public  boolean addStudent( Student student){
        if (students.containsKey(student.getId())){
            return false;
        }
        students.put(student.getId(),student);
        return  true;
    }

    public Student getStudentById(int id){
        return  students.get(id);
    }

    public Map<Integer, Student> getAllStudents() {
        return students;
    }


}
