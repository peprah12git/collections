package com;

import java.util.LinkedHashMap;
import java.util.Map;

public class CourseManagement {
    private int courseCode;
    private String CourseName;

    public CourseManagement(int courseCode, String courseName) {
        this.courseCode = courseCode;
        CourseName = courseName;
    }
    Map<String, CourseManagement> cour = new LinkedHashMap<>();
}
