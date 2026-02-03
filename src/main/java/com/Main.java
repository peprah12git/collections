package com;

public class Main {
    public static void main(String[] args) {

        StudentService studentService = new StudentService();
        CourseServices courseService = new CourseServices();
        RegistrationService registrationService =
                new RegistrationService(studentService, courseService);

        // Students
        studentService.addStudent(new Student(1, "Emmanuel", "emmanuel@mail.com"));
        studentService.addStudent(new Student(2, "Akua", "akua@mail.com"));

        // Courses
        courseService.addCourse(new Course("CS101", "Data Structures"));
        courseService.addCourse(new Course("CS102", "Algorithms"));

        // Registration
        registrationService.registerStudentToCourse(1, "CS101");
        registrationService.registerStudentToCourse(1, "CS102");
        registrationService.registerStudentToCourse(2, "CS101");

        // Output
        System.out.println("Courses for Student 1:");
        registrationService.getCoursesForStudent(1).forEach(System.out::println);

        System.out.println("\nStudents in CS101:");
        registrationService.getStudentsForCourse("CS101").forEach(System.out::println);
    }
}
