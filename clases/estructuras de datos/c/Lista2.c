#include <stdio.h>
int main(){
    int numbers[5]={10,20,30,40,50};
    printf("First element: %d \n", numbers[0]);

    numbers[2]=99; //lo modifico
    printf("modificando tercer elemento %d \n",numbers[2]);

    for (int i=0; i<5;i++){
        printf("%d\n",numbers[i]);
    }
    return 0;
}