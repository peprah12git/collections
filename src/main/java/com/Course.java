package com;

public class Course {
    private String courseCode;
    private String CourseName;

    public Course(String courseCode, String courseName) {
        this.courseCode = courseCode;
        CourseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseName() {
        return CourseName;
    }

    public void setCourseName(String courseName) {
        CourseName = courseName;
    }
}
