#include <stdio.h>

int factorial_recursivo(int num){
    if (num<=0){
        return 1;
    }
    return num*factorial_recursivo(num-1);
}

int main(){

    printf("%i \n",factorial_recursivo(5));
    printf("%i",factorial_recursivo(-3));

    return 0;
}