import java.util.Scanner;

public class Gradetracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        System.out.print("Enter number of subjects: ");
        n = sc.nextInt();

        int[] marks = new int[n];
        int sum = 0;

        // Input marks
        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            sum += marks[i];
        }

        // Calculate average
        double avg = sum / (double) n;

        // Display result
        System.out.println("Total Marks = " + sum);
        System.out.println("Average = " + avg);

        // Grade calculation
        if (avg >= 90)
            System.out.println("Grade: A");
        else if (avg >= 75)
            System.out.println("Grade: B");
        else if (avg >= 60)
            System.out.println("Grade: C");
        else if (avg >= 50)
            System.out.println("Grade: D");
        else
            System.out.println("Grade: Fail");

        sc.close();
    }
}