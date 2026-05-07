public class Fibonaccilterativo {
    public static void main(String[] args) {
        int n = 10;
        System.out.println("Fibonacci Iterativo de " + n + ": " + fibonacciIterativo(n));
    }

    public static int fibonacciIterativo(int n) {
        if (n <= 1) return n;
        int a = 0, b = 1, c;
        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return b;
    }
}