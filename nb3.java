//Q3. Write a Java program to count the number of digits in a given number.
public class nb3 {
    public static void main(String[] args) {
        int number = 123456; // Example number
        int count = 0;

        while (number != 0) {
            number /= 10;
            count++;
        }

        System.out.println("Number of digits: " + count);
    }
}