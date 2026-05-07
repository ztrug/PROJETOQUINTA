def fibonacci_iterativo(n):
    a, b = 0, 1
    for _ in range(n):
        a, b = b, a + b
    return a


# TESTE
n = 14
print(f"Fibonacci de {n} é {fibonacci_iterativo(n)}")