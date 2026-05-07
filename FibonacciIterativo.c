int fibonacciIterativo(int n) {
    int a = 0, b = 1, c, i;
    if (n == 0) return a;
    for (i = 2; i <= n; i++) {
        c = a + b;
        a = b;
        b = c;
    }
    return b;
}

int main() {
    int n = 9;
    printf("Fibonacci Iterativo de %d e: %d", n, fibonacciIterativo(n));
    return 0;
}