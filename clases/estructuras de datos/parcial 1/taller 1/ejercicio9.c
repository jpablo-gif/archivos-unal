#include <stdio.h>
#include <stdlib.h>


int subset(int arr[],int n, int **sub, int *sub_size){


    int max_actual =arr[0];
    int max_global =arr[0];
    int inicio =0, fin =0,temp_inicio =0;

    for(int i=1;i<n;i++){
        if(arr[i]>max_actual+arr[i]){
            max_actual = arr[i];
            temp_inicio =i;
        }else{
            max_actual=max_actual+arr[i];
        }

        if(max_actual > max_global){
            max_global=max_actual;
            inicio = temp_inicio;
            fin=i;
        }
    }


    *sub_size = fin-inicio +1;
    *sub= malloc(*sub_size*sizeof(int));
    for (int i =0;i<*sub_size;i++){
        (*sub)[i] = arr[inicio+i];
    }

    return max_global;


}

int main(){
    int arr[] ={-2,1,-3,4,-1,2,1,-5,4};
    int n = sizeof(arr)/sizeof(arr[0]);

    int *sub =NULL;
    int sub_size=0;

    int suma = subset(arr,n,&sub,&sub_size);

    printf("Suma maxima: %d\n",suma);
    printf("subset:");

    for (int i=0; i< sub_size;i++){
        printf("%d  ",sub[i]);
    }
    printf("\n");

    free(sub);
    return 0;

}