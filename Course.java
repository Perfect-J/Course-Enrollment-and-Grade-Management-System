public class Course {
    private String code;
    private String name;
    private int maxCapacity;
    private int enrolledCount = 0;

    // Static variable tracking total enrollments
    private static int totalEnrolledStudents = 0;

    public Course(String code, String name, int maxCapacity) {
        this.code = code;
        this.name = name;
        this.maxCapacity = maxCapacity;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public int getMaxCapacity() { return maxCapacity; }
    public int getEnrolledCount() { return enrolledCount; }

    public boolean enrollStudent() {
        if (enrolledCount < maxCapacity) {
            enrolledCount++;
            totalEnrolledStudents++;
            return true;
        }
        return false;
    }

    // Static method
    public static int getTotalEnrolledStudents() {
        return totalEnrolledStudents;
    }
}
