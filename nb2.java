//Q2. Write a Java program to calculate the sum of digits of a given number.
public class nb2 {
    public static void main(String[] args) {
        int number = 12345; // Example number
        int sumOfDigits = 0;

        while (number != 0) {
            int digit = number % 10;
            sumOfDigits += digit;
            number /= 10;
        }

        System.out.println("Sum of digits: " + sumOfDigits);
    }
}