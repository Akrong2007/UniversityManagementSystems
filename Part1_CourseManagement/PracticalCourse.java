public class PracticalCourse extends Course {

    private int laboratoryHours;
    private String equipmentRequired;

    // Constructor
    public PracticalCourse(String courseCode,
                           String courseTitle,
                           int creditHours,
                           String department,
                           int laboratoryHours,
                           String equipmentRequired) {

        super(courseCode, courseTitle, creditHours, department);

        if (laboratoryHours < 0) {
            throw new IllegalArgumentException(
                "Laboratory hours cannot be negative."
            );
        }

        this.laboratoryHours = laboratoryHours;
        this.equipmentRequired = equipmentRequired;
    }

    // Override displayCourseDetails()
    @Override
    public void displayCourseDetails() {

        super.displayCourseDetails();

        System.out.println("Laboratory Hours: " + laboratoryHours);
        System.out.println("Equipment Required: " + equipmentRequired);
    }

    // Calculate total weekly hours
    public int calculateTotalWeeklyHours() {

        return calculateCourseLoad() + laboratoryHours;
    }
}
