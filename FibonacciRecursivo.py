def fibonacci_recursivo(n):
    if n <= 1:
        return n
    return fibonacci_recursivo(n - 1) + fibonacci_recursivo(n - 2)

# TESTE
n = 9
print(f"Fibonacci de {n} é {fibonacci_recursivo(n)}")