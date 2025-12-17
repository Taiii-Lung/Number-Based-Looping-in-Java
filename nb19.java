//Q19. Write a Java program to check whether a given number is an Automorphic Number or not.
public class nb19 {
    public static void main(String[] args) {
        int number = 25; // Example number
        int square = number * number;

        if (isAutomorphic(number, square)) {
            System.out.println(number + " is an Automorphic Number.");
        } else {
            System.out.println(number + " is not an Automorphic Number.");
        }
    }

    public static boolean isAutomorphic(int n, int sq) {
        String numStr = Integer.toString(n);
        String sqStr = Integer.toString(sq);
        return sqStr.endsWith(numStr);
    }
}