int fibonacciRecursivo(int n) {
    if (n <= 1) return n;
    return fibonacciRecursivo(n - 1) + fibonacciRecursivo(n - 2);
}

int main() {
    int n = 9;
    printf("Fibonacci Recursivo de %d e: %d", n, fibonacciRecursivo(n));
    return 0;
}