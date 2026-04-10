import java.util.*;

public class CourseManagement {
    private static List<Course> courses = new ArrayList<>();

    // Add new course
    public static void addCourse(String code, String name, int capacity) {
        courses.add(new Course(code, name, capacity));
        System.out.println("Course added successfully.");
    }

    public static Course findCourse(String code) {
        for (Course c : courses) {
            if (c.getCode().equalsIgnoreCase(code)) return c;
        }
        return null;
    }

    // Enroll student
    public static void enrollStudent(Student student, Course course) {
        if (course.enrollStudent()) {
            student.enrollCourse(course);
            System.out.println("Enrollment successful.");
        } else {
            System.out.println("Course is full.");
        }
    }

    // Assign grade
    public static void assignGrade(Student student, Course course, double grade) {
        student.assignGrade(course, grade);
        System.out.println("Grade assigned.");
    }

    // Calculate overall grade
    public static double calculateOverallGrade(Student student) {
        double total = 0;
        int count = 0;

        for (Double grade : student.getCourses().values()) {
            if (grade != null) {
                total += grade;
                count++;
            }
        }

        return count == 0 ? 0 : total / count;
    }
}
