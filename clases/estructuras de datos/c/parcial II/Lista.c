#include <stdio.h>

int main(){
    int nums[5];
    int suma=0;

    for (int i=0;i<5;i++){
        printf("ingrese el %d elemento",i+1);
        scanf("%d",&nums[i]);
        suma+=nums[i];
    }
    printf("%d",suma);
    
    return 0;
}