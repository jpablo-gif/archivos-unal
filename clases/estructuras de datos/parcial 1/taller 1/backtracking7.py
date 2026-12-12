def parentesis(n,current=None,position=0,abiertos=0,cerrados=0):

    if current is None:
        current=['']*(2*n) #crea matris de tamaño 2n


    if position ==2*n:
        print(''.join(current))# caso base, si la posicion es igual a lo que queremos llegar
        return

    if abiertos <n:
        current[position]='(' #si habiertos es menor a n, añade un abierto
        parentesis(n,current,position+1,abiertos+1,cerrados)

    if cerrados <abiertos: #si cerrado es menor a n añade un cerrado
        current[position]=')'
        parentesis(n,current,position+1,abiertos,cerrados+1)

    #la gracia aqui esta en las recursiones, seguidas, por cada
    #abierto, el siguiente if tiene que ejecutarse y crear un cerrado
    #complejidad o(4^n)