import time

def linear_search(arr, objetivo):
    """Búsqueda lineal: O(n)"""
    for i in range(len(arr)):
        if arr[i] == objetivo:
            return i
    return -1

def binary_search(arr, objetivo):
    """Búsqueda binaria: O(log n) - requiere lista ordenada"""
    izquierda = 0
    derecha = len(arr) - 1
    
    while izquierda <= derecha:
        medio = (izquierda + derecha) // 2
        
        if arr[medio] == objetivo:
            return medio
        elif arr[medio] < objetivo:
            izquierda = medio + 1
        else:
            derecha = medio - 1
    
    return -1

# Lista de 1,000,000 elementos ordenados
arr = list(range(1_000_000))

# Búsqueda lineal
start = time.time()
resultado_linear = linear_search(arr, 999_999)
print(f"Linear search took: {time.time() - start:.6f} segundos")
print(f"Resultado: índice {resultado_linear}")

# Búsqueda binaria
start = time.time()
resultado_binary = binary_search(arr, 999_999)
print(f"Binary search took: {time.time() - start:.6f} segundos")
print(f"Resultado: índice {resultado_binary}")