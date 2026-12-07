import java.util.ArrayList;

public class AssessmentManager {

    public static void main(String[] args) {

        ArrayList<Assessment> assessments = new ArrayList<>();

        // Examination assessments
        assessments.add(new ExaminationAssessment("EX001", "John Mensah", "UG001", 25, 65));
        assessments.add(new ExaminationAssessment("EX002", "Mary Owusu", "UG002", 20, 42));

        // Project assessments
        assessments.add(new ProjectAssessment("PR001", "David Asante", "UG003", 45, 40));
        assessments.add(new ProjectAssessment("PR002", "Sarah Boateng", "UG004", 35, 30));

        // Practical assessments
        assessments.add(new PracticalAssessment("PA001", "Peter Osei", "UG005", 55, 35));
        assessments.add(new PracticalAssessment("PA002", "Grace Addo", "UG006", 40, 25));

        double totalScore = 0;

        System.out.println("UNIVERSITY ASSESSMENT PROCESSING SYSTEM");

        // Display all assessments and calculate scores
        for (Assessment assessment : assessments) {

            System.out.println("\n-----------------------------");

            assessment.displayAssessmentDetails();

            double finalScore = assessment.calculateFinalScore();

            System.out.println("Final Score: " + finalScore);

            totalScore += finalScore;
        }

        // Calculate average score
        double averageScore = totalScore / assessments.size();

        System.out.printf("%nAverage Final Score: %.2f%n", averageScore);

        // Display students who scored at least 70
        System.out.println("\nSTUDENTS WHO SCORED AT LEAST 70:");

        for (Assessment assessment : assessments) {

            double score = assessment.calculateFinalScore();

            if (score >= 70) {
                System.out.println(assessment.studentName + " - " + score);
            }
        }
    }
}