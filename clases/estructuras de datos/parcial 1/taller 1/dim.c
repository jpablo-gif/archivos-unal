//#include <stdio.h>
//int c=0,m=1,m2;
//int dim(int a,int n){
//    if (c!=n){
//        m*=a;
//        c++;
//        return dim(a,n);
//    }
//    c=0;
//    m2=m;//o(n)
//    m=1;
//    return m2;
//}

long long potencia(int a, int b) {
    // Caso base: cualquier número elevado a 0 es 1
    if (b == 0) {
        return 1;
    }
    // Paso recursivo: a^b = a * a^(b-1) //o(n)
    else {
        return a * potencia(a, b - 1);
    }
}

int main(){
    printf("%lld",potencia(2,63));
}