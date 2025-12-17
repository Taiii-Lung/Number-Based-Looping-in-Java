//Q21. Write a Java program to check whether a given integer is a power of 3 or not.
public class nb21 {
    public static void main(String[] args) {
        int number = 27; // Example number
        boolean isPowerOfThree = false;

        if (number > 0) {
            while (number % 3 == 0) {
                number /= 3;
            }
            if (number == 1) {
                isPowerOfThree = true;
            }
        }

        if (isPowerOfThree) {
            System.out.println(number + " is a power of 3.");
        } else {
            System.out.println(number + " is not a power of 3.");
        }
    }
}