#include <stdio.h>

int esta_en(int n,int arr [],int size){
    for(int i=0;i<size;i++){
        if(arr[i]==n){
            return 1;
        }
    }
    return 0;
}

void P(int arr[],int size,int n,int current[]){
    if (size==n){
        printf("[");
        for (int i=0;i<size;i++){
            printf("%d",current[i]);
            if (i<size-1){
                printf(", ");
            }
        }
        printf("]\n");
        return;
    }

    for(int i=0;i<n;i++){
        int x = arr[i];


        if (esta_en(x,current,size)){
            continue;
        }

        current[size]=x;
        size++;

        P(arr,size,n,current);


        size--;
    }
}


int main(){
    int arr[]={1,2,3,5};
    int n=4;
    int current[4];

    P(arr,0,n,current);

    return 0;
}