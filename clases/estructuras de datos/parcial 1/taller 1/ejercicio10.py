def P(arr,current=None):

  if current==None:
     current =[]

  if len(current) == len(arr):
    print(current)
    return 
     

  for x in arr:
    if(x  in current):
      continue

    current.append(x)
    P(arr,current)
    current.pop()
      
    

    

    
