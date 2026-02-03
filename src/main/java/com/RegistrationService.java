package com;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class RegistrationService {

    private StudentService studentService; // To check if student exists
    private CourseServices courseService;   // To check if course exists

    // Map: Student ID -> Set of Courses registered
    private Map<Integer, Set<Course>> studentCourses = new HashMap<>();

    // Optional: Map: Course Code -> Set of Students (reverse lookup)
    private Map<String, Set<Student>> courseStudents = new HashMap<>();

    // Constructor
    public RegistrationService(StudentService studentService, CourseServices courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    /**
     * Register a student for a course
     */
    public boolean registerStudentToCourse(int studentId, String courseCode) {
        // Check if student exists
        Student student = studentService.getStudentById(studentId);
        if (student == null) {
            System.out.println("Student not found: " + studentId);
            return false;
        }

        // Check if course exists
        Course course = courseService.getCourseByCode(courseCode);
        if (course == null) {
            System.out.println("Course not found: " + courseCode);
            return false;
        }

        // Get or create the student's course set
        Set<Course> courses = studentCourses.getOrDefault(studentId, new HashSet<>());

        // Prevent duplicate registration
        if (!courses.add(course)) {
            System.out.println("Student already registered for course: " + courseCode);
            return false;
        }

        // Update the map
        studentCourses.put(studentId, courses);

        // Optional: Update reverse lookup map
        Set<Student> studentsInCourse = courseStudents.getOrDefault(courseCode, new HashSet<>());
        studentsInCourse.add(student);
        courseStudents.put(courseCode, studentsInCourse);

        System.out.println("Student " + student.getName() + " registered for course " + courseCode);
        return true;
    }

    /**
     * Unregister a student from a course
     */
    public boolean unregisterStudentFromCourse(int studentId, String courseCode) {
        Set<Course> courses = studentCourses.get(studentId);
        if (courses == null || !courses.remove(courseService.getCourseByCode(courseCode))) {
            System.out.println("Student is not registered for course: " + courseCode);
            return false;
        }

        // Optional: Remove from reverse map
        Set<Student> studentsInCourse = courseStudents.get(courseCode);
        if (studentsInCourse != null) {
            studentsInCourse.remove(studentService.getStudentById(studentId));
        }

        System.out.println("Student " + studentId + " unregistered from course " + courseCode);
        return true;
    }

    /**
     * Get all courses for a student
     */
    public Set<Course> getCoursesForStudent(int studentId) {
        return studentCourses.getOrDefault(studentId, new HashSet<>());
    }

    /**
     * (Optional) Get all students in a course
     */
    public Set<Student> getStudentsInCourse(String courseCode) {
        return courseStudents.getOrDefault(courseCode, new HashSet<>());
    }
}
