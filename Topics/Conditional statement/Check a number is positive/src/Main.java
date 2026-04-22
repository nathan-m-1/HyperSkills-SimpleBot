import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // start coding here
        int number = scanner.nextInt();

        boolean isPositive = number > 0;

        System.out.println(isPositive ? "YES" : "NO");
    }
}