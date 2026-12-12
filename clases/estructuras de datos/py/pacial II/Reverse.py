def reverse(arr):
    c=[] #O(n) espacial
    for i in range(1,len(arr)+1): #O(n) temporal
        c.append(arr[-i])

    return c


