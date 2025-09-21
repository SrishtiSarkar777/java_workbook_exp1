import java.util.Scanner;

public class TimetakeninMins {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Srishti Sarkar - Roll number: 24csu351");
        System.out.println("Enter the input in mins");

        int mins = sc.nextInt();

        int totalDays = mins / 1440;  
        int years = totalDays / 365;
        int remaining = totalDays % 365;

        int months = remaining / 30;
        int days = remaining % 30;

        System.out.println("Total time: " + years + " years, " + months + " months, and " + days + " days");
    }
}


