public class FibonacciRecursivo {
    public static void main(String[] args) {
        int n = 10;
        System.out.println("Fibonacci Recursivo de " + n + ": " + fibonacciRecursivo(n));
    }

    public static int fibonacciRecursivo(int n) {
        if (n <= 1) return n;
        return fibonacciRecursivo(n - 1) + fibonacciRecursivo(n - 2);
    }
}