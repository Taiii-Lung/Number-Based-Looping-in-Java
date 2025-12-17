//Q17. Write a Java program to check whether a given number is a Harshad Number or not.
public class nb17 {
    public static void main(String[] args) {
        int number = 18; // Example number
        int sumOfDigits = 0;
        int originalNumber = number;

        while (number != 0) {
            sumOfDigits += number % 10;
            number /= 10;
        }

        if (originalNumber % sumOfDigits == 0) {
            System.out.println(originalNumber + " is a Harshad Number.");
        } else {
            System.out.println(originalNumber + " is not a Harshad Number.");
        }
    }
}