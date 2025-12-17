//Q5. Write a Java program to reverse a given number.
public class nb5 {
    public static void main(String[] args) {
        int number = 12345; 
        int reversedNumber = 0;

        while (number != 0) {
            int digit = number % 10;
            reversedNumber = reversedNumber * 10 + digit;
            number /= 10;
        }

        System.out.println("Reversed number: " + reversedNumber);
    }
}