import java.util.*;

public class MainSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n===== Course Management System =====");
            System.out.println("1. Add Course");
            System.out.println("2. Add Student");
            System.out.println("3. Enroll Student");
            System.out.println("4. Assign Grade");
            System.out.println("5. Calculate Overall Grade");
            System.out.println("6. View Total Enrollments");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Course Code: ");
                        String code = scanner.nextLine();
                        System.out.print("Course Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Capacity: ");
                        int cap = scanner.nextInt();
                        CourseManagement.addCourse(code, name, cap);
                        break;

                    case 2:
                        System.out.print("Student Name: ");
                        String sName = scanner.nextLine();
                        System.out.print("Student ID: ");
                        String sId = scanner.nextLine();
                        students.add(new Student(sName, sId));
                        System.out.println("Student added.");
                        break;

                    case 3:
                        System.out.print("Student ID: ");
                        String id = scanner.nextLine();
                        System.out.print("Course Code: ");
                        String cCode = scanner.nextLine();

                        Student stu = students.stream()
                                .filter(s -> s.getId().equals(id))
                                .findFirst().orElse(null);
                        Course course = CourseManagement.findCourse(cCode);

                        if (stu != null && course != null) {
                            CourseManagement.enrollStudent(stu, course);
                        } else {
                            System.out.println("Invalid student or course.");
                        }
                        break;

                    case 4:
                        System.out.print("Student ID: ");
                        id = scanner.nextLine();
                        System.out.print("Course Code: ");
                        cCode = scanner.nextLine();
                        System.out.print("Grade: ");
                        double grade = scanner.nextDouble();

                        stu = students.stream()
                                .filter(s -> s.getId().equals(id))
                                .findFirst().orElse(null);
                        Course course2 = CourseManagement.findCourse(cCode);

                        if (stu != null && course2 != null) {
                            CourseManagement.assignGrade(stu, course2, grade);
                        } else {
                            System.out.println("Invalid student or course.");
                        }
                        break;

                    case 5:
                        System.out.print("Student ID: ");
                        id = scanner.nextLine();
                        stu = students.stream()
                                .filter(s -> s.getId().equals(id))
                                .findFirst().orElse(null);

                        if (stu != null) {
                            double avg = CourseManagement.calculateOverallGrade(stu);
                            System.out.println("Overall Grade: " + avg);
                        }
                        break;

                    case 6:
                        System.out.println("Total Enrollments: " +
                                Course.getTotalEnrolledStudents());
                        break;

                    case 7:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: Invalid input.");
                scanner.nextLine();
            }
        }
    }
}