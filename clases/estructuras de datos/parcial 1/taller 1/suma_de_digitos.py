def suma_digitos(num,sum=0):
    if num<10:
        sum+=num
        return sum
    sum+=num%10
    nuevo=num//10 #logaritmico por que divide el problema o(ln(n)) tanto en espacio como en tiempo

    return suma_digitos(nuevo,sum)

print(suma_digitos(123456789))
