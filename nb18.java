//Q18. Write a Java program to check whether a given number is a Buzz Number or not.
public class nb18 {
    public static void main(String[] args) {
        int number = 35; // Example number

        if (isBuzzNumber(number)) {
            System.out.println(number + " is a Buzz Number.");
        } else {
            System.out.println(number + " is not a Buzz Number.");
        }
    }

    public static boolean isBuzzNumber(int n) {
        return (n % 7 == 0) || (n % 10 == 7);
    }
}