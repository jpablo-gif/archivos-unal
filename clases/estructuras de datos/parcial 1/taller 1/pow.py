def pow(a,n,c=0,m=1):
    if c==n:
        return m
    m*=a
    c+=1
    return pow(a,n,c,m) #complejidad o(n) tanto espacial como temporal

print(pow(2,64))
    
