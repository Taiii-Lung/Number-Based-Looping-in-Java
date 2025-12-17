//Q15. Write a Java program to check whether a given number is a Perfect Number or not.
public class nb15 {
    public static void main(String[] args) {
        int number = 28; // Example number
        int sum = 0;

        for (int i = 1; i <= number / 2; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }

        if (sum == number) {
            System.out.println(number + " is a Perfect Number.");
        } else {
            System.out.println(number + " is not a Perfect Number.");
        }
    }
}