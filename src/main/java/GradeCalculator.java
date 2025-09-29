import java.util.Scanner;

public class GradeCalculator {

    Scanner sc = new Scanner(System.in);

    int totalSubjects, obtainedMarks;
    double percentage;

    public void start() {
        System.out.println("\n---- STUDENT GRADE CALCULATOR ----");

        System.out.print("\nHow Many subjects You Have : ");
        totalSubjects = sc.nextInt();

        if (totalSubjects < 1)
            return;

        for (int i = 1; i <= totalSubjects; i++) {
            System.out.print("\nEnter Marks in Subject " + i + " : ");
            takeSubMark();
        }
        calcPercentage();
        displayResult();
        sc.close();
    }

    public void calcPercentage() {
        percentage = (double) obtainedMarks / (totalSubjects * 100) * 100;
    }

    public String calcGrade() {

        if (percentage >= 90)
            return "A";
        else if (percentage >= 80)
            return "B";
        else if (percentage >= 70)
            return "C";
        else if (percentage >= 50)
            return "D";
        else if (percentage >= 30)
            return "E";
        else
            return "F";
    }

    public void takeSubMark() {

        int marks;

        while (true) {
            marks = sc.nextInt();
            if (marks >= 0 && marks <= 100)
                break;
            System.out.print("Invalid Marks! \nEnterAgain : ");
        }
        obtainedMarks += marks;
    }

    public void displayResult() {
        System.out.println("\n---- YOUR RESULT ----");
        System.out.println("Total Marks Obtained : " + obtainedMarks + "\nYour Percentage : " + percentage + "\nYour Grade : " + calcGrade());
    }

    public static void main(String[] args) {
        new GradeCalculator().start();
    }
}
