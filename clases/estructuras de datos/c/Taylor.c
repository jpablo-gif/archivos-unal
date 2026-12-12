#include <stdio.h>
#include <math.h>

int factorial(int a){
    double factorial=1;
    for(int i=1; i<=a;i++){
        factorial*=i;
    }
    return factorial;
}

int main(){
  float x=0,suma=0;
  
  printf("escriba un numero \n");
  scanf("%f",&x);

  for(int i=0;i<=20;i++){
    suma+=pow(-1,i)*pow(x,2*i+1)/factorial(2*i+1);
  }
  printf("%f",suma);
  return 0;
}
//o(n^2)