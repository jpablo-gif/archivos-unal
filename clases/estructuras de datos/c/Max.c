#include <stdio.h>

float max(int arr[],int size ){
    float mayor = arr[0];
    for (int i=1;i<size;i++){
        if(arr[i]>mayor){
            mayor=arr[i];
        }
    }
    return mayor;
}

int main(){
    int lista[10]={1,3,5,12,5,93,1,565,1,2};
    int size= sizeof(lista)/sizeof(lista[0]);

    printf("mayor = %.2f",max(lista,size));

    return 0;
}