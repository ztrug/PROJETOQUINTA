def binary_search(arr, x):
    low = 0
    high = len(arr) - 1
    while low <= high:
        mid = (low + high) // 2  # // é o operador de divisão inteira
        if arr[mid] == x:
            return mid
        elif arr[mid] < x:
            low = mid + 1
        else:
            high = mid - 1
    return -1

    # TESTE
lista = [1, 3, 5, 7, 9, 11]
valor = 7

resultado = binary_search(lista, valor)

if resultado != -1:
    print(f"Elemento encontrado na posição {resultado}")
else:
    print("Elemento não encontrado")