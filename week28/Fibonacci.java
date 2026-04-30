package week28;
public class Fibonacci {

    public static int fibonacci(int n) {
        if (n <= 0) return 0;
        if (n == 1) return 1;

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void printSeries(int current, int limit) {
        if (current > limit) return;

        System.out.print(fibonacci(current) + " ");

        printSeries(current + 1, limit);
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.print("Fibonacci Series: ");
        printSeries(0, n);
    }
}