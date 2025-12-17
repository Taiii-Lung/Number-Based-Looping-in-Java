//Q4. Write a Java program to print the product of digits of a given number.
public class nb4 {
    public static void main(String[] args) {
        int number = 1234; // Example number
        int productOfDigits = 1;

        while (number != 0) {
            int digit = number % 10;
            productOfDigits *= digit;
            number /= 10;
        }

        System.out.println("Product of digits: " + productOfDigits);
    }
}