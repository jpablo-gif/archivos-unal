def mx(arr):
    if not arr:
        return None
    c=arr[0]
    for a in arr:
        if c<a:
            c=a
    return c

def duplicado(arr):
    if not arr:
        return None

    for i in range(len(arr)):
        for j in range(i+1,len(arr)):
            if arr[i]==arr[j]:
                return True
    return False

def duplicado2(arr):
    seen=[]
    for item in arr:
        if item in seen:
            return True
        seen.append(item)
    return False

nums=[1,2,5,4,5]
print(duplicado2(nums))


    