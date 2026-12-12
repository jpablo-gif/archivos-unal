def binarysum(a,b):
    result=[]*(len(a)+1) #o(n) en memoria o(1) en tiempo
    carry=0#o(1)
    for i in range(len(a)-1,-1,-1): #o(n)
        partial=a[i]+b[i]+carry #o(1)
        result[i+1]=partial%2 #o(1)
        carry=partial//2 #o(1)
    result[0]=carry #o()
    return result #o(1)
#o(n) en tiempo y en memoria

    
        
