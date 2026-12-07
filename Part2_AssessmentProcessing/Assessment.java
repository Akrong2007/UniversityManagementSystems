public abstract class Assessment {

    // Protected attributes
    protected String assessmentId;
    protected String studentName;
    protected String studentId;

    // Constructor
    public Assessment(String assessmentId,
                      String studentName,
                      String studentId) {

        this.assessmentId = assessmentId;
        this.studentName = studentName;
        this.studentId = studentId;
    }

    // Abstract method
    public abstract double calculateFinalScore();

    // Display assessment details
    public void displayAssessmentDetails() {

        System.out.println("Assessment ID: " + assessmentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Student ID: " + studentId);
    }
}