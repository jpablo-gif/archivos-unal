def has_pair_sum_A(lst, target):
    n = len(lst) #o(1)
    for i in range(n):#o(n)
        for j in range(i + 1, n):#o(n)
            if lst[i] + lst[j] == target:#o(1)
                return True#o(1)
    return False#o(1)
#complejidad final o(n^2)

def has_pair_sum_B(lst, target):
    seen = set() #o(1) en tiempo o(n) en memoria
    for number in lst:#o(n)
        complement = target - number #o(1)
        if complement in seen:#o(n)
            return True#o(1)
        seen.add(number)#o(1)
    return False#o(1)
#complejidad total o(n^2) e o(n) espacial
