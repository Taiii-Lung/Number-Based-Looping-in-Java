//Q12. Write a Java program to find the sum of all factors of a given number.
public class nb12 {
    public static void main(String[] args) {
        int number = 28; // Example number
        int sumOfFactors = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                sumOfFactors += i;
            }
        }

        System.out.println("Sum of factors: " + sumOfFactors);
    }
}