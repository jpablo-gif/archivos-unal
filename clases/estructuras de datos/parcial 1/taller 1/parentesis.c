#include <stdio.h>
#define MAX 200

char current[MAX];

void parentesis(int n,int position,int abiertos, int cerrados){

    if (position ==2*n){
        current[position]='\0';
        printf("%s\n",current);
        return;
    } 

    if(abiertos<n){
        current[position]='(';
        parentesis(n,position+1,abiertos+1,cerrados);
    }

    if (cerrados<abiertos){
        current[position]=')';
        parentesis(n,position+1,abiertos,cerrados+1);
    }
}

int main(){
    int n=4;

    parentesis(n,0,0,0);

    printf("\n \n");

    parentesis(3,0,0,0);

    return 0;
}

//#include <stdio.h>

//void parentesis(int n, char *current, int position, int abiertos, int cerrados) {
    //if (position == 2 * n) {
//        current[position] = '\0';
//        printf("%s\n", current);
//        return;
//    }
//    
//    if (abiertos < n) {
//        current[position] = '(';
//        parentesis(n, current, position + 1, abiertos + 1, cerrados);
//    }
//    
//    if (cerrados < abiertos) {
//        current[position] = ')';
//        parentesis(n, current, position + 1, abiertos, cerrados + 1);
//    }
//}
//
//int main() {
//    int n = 3;
//    char current[2 * n + 1];
//    parentesis(n, current, 0, 0, 0);
//    return 0;
//}