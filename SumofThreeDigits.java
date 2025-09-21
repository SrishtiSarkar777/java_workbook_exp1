import java.util.Scanner;

public class SumofThreeDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Srishti Sarkar - Roll number: 24csu351");
        System.out.println("Enter the 3 number digit");
        int digit = sc.nextInt();
        int a=digit/100;
        int b=(digit%100)/10;
        int c=(digit%100)%10;
        System.out.println("sum of all digits will be:" + (c+b+a));
    }
}