def has_pair_sum_A(lst, target):
    n = len(lst)
    for i in range(n): #o(n)
        for j in range(i + 1, n):#o(n-1)
            if lst[i] + lst[j] == target: #o(1)
                return True #o(1)
    return False #o(1)

#temporar o(n^2)
#espacial o(1)
#mejor caso: que el numero target sea la suma de los dos primeros indices del array o(1)
# con n=10.000, el algoritmo haria en el peor caso 100.000.000
#con n=1.000.000 el algoritmo haria 1.000.000.000.000.000
#no consume tanta memoria

def has_pair_sum_B(lst, target):
    seen = set() #o(n) en memoria #o(1) en tiempo
    for number in lst:  #o(n)
        complement = target - number#o(1)
        if complement in seen: #o(1) por las tablas de hash
            return True #o(1)
        seen.add(number) #o(1)
    return False #o(1)
#temporar o(n)
#espacial o(n)
#el segundo usa mas memoria
#mejor caso: que en el segundo caso el complemento que se necesite sea el numero del primer caso o(1)
# con n=10.000, el algoritmo haria en el peor caso 10.000
#con n=1.000.000 el algoritmo haria 1.000.000
#en comparaciones muuy grandes donde los pares esten al final de la lista, este no es preferible, por que agregara todos lo elementos de la lista en el conjunto