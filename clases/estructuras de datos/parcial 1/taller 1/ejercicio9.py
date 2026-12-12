def subset(arr,c=None):
  if c==None:
    c=[]
    c.append(arr)

  iz=arr[1:]
  ri=arr[:-1]

  if len(iz)<1 and len(ri)<1:
    mayor=c[0]

    for x in c:
       if sum(x)>sum(mayor):
        mayor=x
    return mayor

  if iz not in c:
    c.append(iz)
  if ri not in c:
    c.append(ri)

  return subset(iz,c) and subset(ri,c)
#espacial o(2^n), temporal (n*2^n): se crean 2^n arrglos que los almacenamos en un espaci de tamaño n 

    