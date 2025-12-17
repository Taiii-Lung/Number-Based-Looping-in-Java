//Q20. Write a Java program to check whether a given number is a Magic Number or not.
public class nb20 {
    public static void main(String[] args) {
        int number = 19; // Example number

        if (isMagicNumber(number)) {
            System.out.println(number + " is a Magic Number.");
        } else {
            System.out.println(number + " is not a Magic Number.");
        }
    }

    public static boolean isMagicNumber(int n) {
        while (n > 9) {
            int sum = 0;
            while (n != 0) {
                sum += n % 10;
                n /= 10;
            }
            n = sum;
        }
        return n == 1;
    }
}