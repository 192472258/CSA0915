import java.util.Scanner;

public class THIRD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }
        int age = sc.nextInt();
        sc.close();

        if (age < 0) {
            System.out.println("Invalid age");
        } else if (age >= 18) {
            System.out.println("You are eligible for voting.");
        } else {
            int yearsLeft = 18 - age;
            System.out.println("You are not eligible for voting.");
            System.out.println("Years left to be eligible: " + yearsLeft);
        }
    }
}
