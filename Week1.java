import java.util.Scanner;

// Program to add two numbers
public class AddTwoNumbers {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Declaring variables
        int num1;
        int num2;
        int sum;

        // Taking user input
        System.out.print("Enter first number: ");
        num1 = input.nextInt();

        System.out.print("Enter second number: ");
        num2 = input.nextInt();

        // Arithmetic operation
        sum = num1 + num2;

        // Display result
        System.out.println("Sum = " + sum);
    }
}