//Q9. Write a Java program to find the GCD of two numbers.
public class nb9 {
    public static void main(String[] args) {
        int num1 = 56; 
        int num2 = 98; 

        while (num2 != 0) {
            int temp = num2;
            num2 = num1 % num2;
            num1 = temp;
        }

        System.out.println("GCD is: " + num1);
    }
}