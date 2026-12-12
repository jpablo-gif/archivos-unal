def permute(elements):
    if len(elements) == 0: #o(1)
        return [[]] #o(1)
    result = [] #o(1) espacial o(n)
    for i in range(len(elements)): #o(n)
        current = elements[i]#o(1)
        remaining = elements[:i] + elements[i+1:]#o(n)// concatena listas
        for p in permute(remaining):# o(n-1!)
            result.append([current] + p) #o(n)
    return result#o(1) //la concatenacion vale o(n)

nums = [1,2,3]
print("All permutations:", permute(nums))