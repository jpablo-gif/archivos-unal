#include <stdio.h>
int add_numbers(int arr[],int size){
    int sum =0;
    for(int i=0;i<size;i++){
        sum+=arr[i];
    }
    return sum;
}
int main(){
    int arr[4]={1,2,3,4};//por que especifica el tamaño
    printf("Sum= %i \n",add_numbers(arr,4));
    return 0;
}
//o(n)