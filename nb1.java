//Q1. Write a Java program to print the factorial of a given number N.
public class nb1 {
    public static void main(String[] args) {
        int N = 5; // Example number
        int factorial = 1;

        for (int i = 1; i <= N; i++) {
            factorial *= i;
        }

        System.out.println("Factorial of " + N + " is: " + factorial);
    }
}