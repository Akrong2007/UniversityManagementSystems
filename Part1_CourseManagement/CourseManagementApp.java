public class CourseManagementApp {

    public static void main(String[] args) {

        // Creating two practical courses
        PracticalCourse practical1 = new PracticalCourse(
            "CS101",
            "Computer Programming",
            3,
            "Computer Science",
            2,
            "Computers"
        );

        PracticalCourse practical2 = new PracticalCourse(
            "CS202",
            "Database Laboratory",
            2,
            "Computer Science",
            3,
            "Computers and Database Software"
        );

        // Creating two theoretical courses
        TheoreticalCourse theoretical1 = new TheoreticalCourse(
            "MA101",
            "Calculus",
            3,
            "Mathematics",
            3,
            "Examination"
        );

        TheoreticalCourse theoretical2 = new TheoreticalCourse(
            "IT201",
            "Database Fundamentals",
            2,
            "Information Technology",
            2,
            "Continuous Assessment"
        );

        // Storing all courses in an array
        Course[] courses = {
            practical1,
            practical2,
            theoretical1,
            theoretical2
        };

        System.out.println("UNIVERSITY COURSE MANAGEMENT SYSTEM");

        // Displaying all course details
        for (Course course : courses) {

            System.out.println("\n----------------------------");

            course.displayCourseDetails();

            System.out.println(
                "Course Load: " + course.calculateCourseLoad()
            );

            // Checking for practical courses
            if (course instanceof PracticalCourse) {

                PracticalCourse practical =
                    (PracticalCourse) course;

                System.out.println(
                    "Total Weekly Hours: "
                    + practical.calculateTotalWeeklyHours()
                );
            }
        }

        // Testing invalid credit hours
        System.out.println("\nINVALID CREDIT HOURS TEST");

        try {

            Course invalidCourse = new Course(
                "CS999",
                "Invalid Course",
                0,
                "Computer Science"
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                "Validation Successful: " + e.getMessage()
            );
        }
    }
}
