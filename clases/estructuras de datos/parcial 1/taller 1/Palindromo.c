#include <stdio.h>
#include <stdbool.h>

bool isPalindrom(int arr[],int size){
    if (size<=1){
        return true;
    }
    if (arr[0]!=arr[size-1]){
        return false;
    }
    return isPalindrom(arr+1,size -2);
}

int main(){

    int uno[10]={1,2,3,4,5,6,7,8,9,10};
    int dos[5]={3,3,3,3,3};
    int tres[4]={2,1,1,2};
    int cuatro[2]={1,8};

    printf("%s \n",isPalindrom(uno,10)?"true":"false");
    printf("%s \n",isPalindrom(dos,5)?"true":"false");
    printf("%s \n",isPalindrom(tres,4)?"true":"false");
    printf("%s \n",isPalindrom(cuatro,2)?"true":"false");

    return 0;
}