import java.util.Scanner;

public class Temp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Srishti Sarkar - Roll number: 24csu351");
        System.out.println("Enter the input in F");
        double F = sc.nextDouble();

        System.out.println("Result in Celsius" + ((F-32)/1.8));
    }
}