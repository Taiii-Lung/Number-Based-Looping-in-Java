//Q16. Write a Java program to check whether a given number is a Neon Number or not.
public class nb16 {
    public static void main(String[] args) {
        int number = 9; // Example number
        int square = number * number;
        int sumOfDigits = 0;

        while (square != 0) {
            sumOfDigits += square % 10;
            square /= 10;
        }

        if (sumOfDigits == number) {
            System.out.println(number + " is a Neon Number.");
        } else {
            System.out.println(number + " is not a Neon Number.");
        }
    }
}