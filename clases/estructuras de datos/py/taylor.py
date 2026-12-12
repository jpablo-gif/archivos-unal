import math

def taylor(numero:float,max_iter: int =20, tolerancia: float = 1e-12):
    suma=0
    for n in range(max_iter):
        suma+=math.pow(-1,n)*(math.pow(numero,2*n+1)/math.factorial(2*n+1))
        #math.pow o(1)
        #math.pow(numero,2n+1) O(log n)
        #math.factorial(2n+1) O(n)

        if abs(suma)<tolerancia:
            break

    return suma, n+1

a=float(input("escriba un numero"))

print(taylor(a))
#complejidad total o(n^2)


