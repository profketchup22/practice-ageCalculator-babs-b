import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the age of the person: ");
        int age = scanner.nextInt();

        int total = 100 - age;
        System.out.println("You have " + total + " years until you are 100 years old");
    }
}