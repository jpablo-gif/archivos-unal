def factorial_recursivo(num):
    if num <=1:
        return 1
    return num*factorial_recursivo(num-1)
#complejidad mejor caso o(1), peor o(n), el mejor caso seria
#1 o 0, y para evitar inconvenientes con negativos acordamos que 
#num <=1, asi ya que el factorial no esta definido para numeros negativos
#pues nunca terminaria, pues tratamos de controlar eso, entonces si se ingresa un 
#negativo dara el mejor caso que es 1.
print(factorial_recursivo(-500))
print(factorial_recursivo(5))