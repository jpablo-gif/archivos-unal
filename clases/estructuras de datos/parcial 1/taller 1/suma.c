#include <stdio.h>

int suma(int num, int sum){
    if (num <10){
        
        return sum+num;
    }
    
    return suma(num/10,sum+num%10);
}

int main(){
    printf("%d ",suma(123456789,0));
    return 0;
}

//#include <stdio.h>
//int sum=0,nuevo=0;
//int suma(int num){
//    if (num <10){
//        sum+=num;
//        return sum;
//   }
//   sum+=num%10;
//    nuevo=num/10;
//    return suma(nuevo);
//}
//int main(){
//    printf("%d ",suma(123456789));
//    return 0;
//}