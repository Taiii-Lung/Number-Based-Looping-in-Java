//Q23. Write a Java program to find N power of M (Exponentiation) without using built-in functions.
public class nb23 {
    public static void main(String[] args) {
        int base = 2; // N
        int exponent = 5; // M
        int result = 1;

        for (int i = 0; i < exponent; i++) {
            result *= base;
        }

        System.out.println(base + " raised to the power of " + exponent + " is: " + result);
    }
}