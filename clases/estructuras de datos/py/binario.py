def binario(arr1,arr2):
    c=[]
    s=0
    for i in range(len(arr1)-1,-1,-1):

        if s==0:
           if (arr1[i]+arr2[i]==0):
              c.append(0)
           if (arr1[i]+arr2[i]==2):
              c.append(0)
              s=1
           if (arr1[i]+arr2[i]==1):
              c.append(1)
        if s==1:
           if (arr1[i]+arr2[i]==0):
              c.append(1)
              s=0
           if (arr1[i]+arr2[i]==1):
               c.append(0)
               s=1
           if (arr1[i]+arr2[i]==2):
              c.append(1)
              s=1
    if s==1:
       c.append(1)
    c.reverse()
    return c

print(binario([1,1,1], [1,1,1]))       # [1, 1, 1, 0]      (7+7=14)
print(binario([1,0,1,1], [0,1,1,1]))   # [1, 0, 0, 1, 0]   (11+7=18)
print(binario([1], [1]))               # [1, 0]            (1+1=2)
print(binario([1,1,1,1], [0,0,0,1]))   # [1, 0, 0, 0, 0]   (15+1=16)
print(binario([0], [0]))               # [0]               (0+0=0)

