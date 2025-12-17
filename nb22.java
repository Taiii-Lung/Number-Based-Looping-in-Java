//Q22. Write a Java program to multiply two numbers without using * operator.
public class nb22 {
    public static void main(String[] args) {
        int num1 = 5; // First number
        int num2 = 4; // Second number
        int result = 0;

        for (int i = 0; i < num2; i++) {
            result += num1;
        }

        System.out.println("The product of " + num1 + " and " + num2 + " is: " + result);
    }
}