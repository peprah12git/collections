package com;

import java.util.Collection;
import java.util.LinkedHashMap;

public class CourseServices {
LinkedHashMap<String, Course> courses = new LinkedHashMap<>();

public  boolean  addCourse(Course course){
    if (courses.containsKey(course.getCourseCode())) {
        return false;
    }
    courses.put(course.getCourseCode(), course);
    return true;
  }

    // Get a course by course code
    public Course getCourseByCode(String courseCode) {
        // Directly get the course from the map
        Course course = courses.get(courseCode);

        if (course == null) {
            System.out.println("Course not found for code: " + courseCode);
        }

        return course;
    }
    public Collection<Course> getAllCourses() {
        return courses.values(); // returns a Collection of Course objects
    }

}
