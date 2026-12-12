def es_palindromo(arr):
    if len(arr)<=1:#len cuenra cuantos elementos hay en la lista o(1)
        return True
    
    if arr[0]==arr[-1]:
        return es_palindromo(arr[1:-1])
    return False #complejidad o(n) y espacial o(n)


print(es_palindromo([2,0,0,6,6,0,0,2]))
print(es_palindromo([1]))
print(es_palindromo([2,0,0,6,0,0,2]))
print(es_palindromo([1,4,9,2]))

