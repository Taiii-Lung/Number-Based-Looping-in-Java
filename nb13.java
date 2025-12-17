//Q13. Write a Java program to check whether a given integer is a perfect square or not.
public class nb13 {
    public static void main(String[] args) {
        int number = 36; // Example number
        boolean isPerfectSquare = false;

        if (number >= 0) {
            int sqrt = (int) Math.sqrt(number);
            if (sqrt * sqrt == number) {
                isPerfectSquare = true;
            }
        }

        if (isPerfectSquare) {
            System.out.println(number + " is a perfect square.");
        } else {
            System.out.println(number + " is not a perfect square.");
        }
    }
}