public class Course {

    // Private attributes
    private String courseCode;
    private String courseTitle;
    private int creditHours;
    private String department;

    // Constructor
    public Course(String courseCode, String courseTitle,
                  int creditHours, String department) {

        if (creditHours <= 0) {
            throw new IllegalArgumentException(
                "Credit hours must be greater than zero."
            );
        }

        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.creditHours = creditHours;
        this.department = department;
    }

    // Getters
    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public String getDepartment() {
        return department;
    }

    // Display general course information
    public void displayCourseDetails() {

        System.out.println("Course Code: " + courseCode);
        System.out.println("Course Title: " + courseTitle);
        System.out.println("Credit Hours: " + creditHours);
        System.out.println("Department: " + department);
    }

    // Calculate course load
    public int calculateCourseLoad() {

        return creditHours * 2;
    }
}
