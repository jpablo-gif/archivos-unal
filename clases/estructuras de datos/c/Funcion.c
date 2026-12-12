#include <stdio.h>
int add(int a,int b);
int main(){
    int sum = add(3,5);
    printf("Summ = %i \n",sum);
    return 0;
}
int add(int a, int b){
    return a+b;
}
//o(1)