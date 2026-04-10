import java.util.*;

class Student {
    // Private instance variables (Encapsulation)
    private String name;
    private String id;
    private Map<Course, Double> enrolledCourses; // Course & grade

    // Constructor
    public Student(String name, String id) {
        this.name = name;
        this.id = id;
        this.enrolledCourses = new HashMap<>();
    }

    // Getters & Setters
    public String getName() { return name; }
    public String getId() { return id; }

    public void setName(String name) { this.name = name; }
    public void setId(String id) { this.id = id; }

    // Enroll student in course
    public void enrollCourse(Course course) {
        enrolledCourses.putIfAbsent(course, null);
    }

    // Assign grade
    public void assignGrade(Course course, double grade) {
        if (enrolledCourses.containsKey(course)) {
            enrolledCourses.put(course, grade);
        } else {
            System.out.println("Student not enrolled in this course.");
        }
    }

    public Map<Course, Double> getCourses() {
        return enrolledCourses;
    }
}