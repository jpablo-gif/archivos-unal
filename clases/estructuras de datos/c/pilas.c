#include <stdio.h>
#define MAX 5 //macro (1)

int stack[MAX]; // variable global de tamaño fijo(1)
int top = -1;   // -1 indica que la pila está vacía

// ---- Agregar un elemento al tope de la pila ----
void push(int x) {
    if (top == MAX - 1) {
        printf("Stack Overflow! No se puede insertar %d\n", x);
        return;
    }
    stack[++top] = x;   // primero se incrementa 'top', luego se asigna
}

// ---- Quitar y devolver el elemento del tope ----
int pop() {
    if (top == -1) {
        printf("Stack Underflow! No hay elementos para sacar\n");
        return -1;   // valor centinela que indica fallo
    }
    return stack[top--];   // primero se lee, luego se decrementa 'top'
}

int main() {
    push(10);
    push(20);
    push(30);

    printf("Popped: %d\n", pop());   // 30
    printf("Popped: %d\n", pop());   // 20
    printf("Popped: %d\n", pop());   // 10
    printf("Popped: %d\n", pop());   // underflow: la pila ya está vacía

    // llenar la pila para probar el overflow
    push(1); push(2); push(3); push(4); push(5);
    push(6);   // overflow: la pila ya está llena (MAX = 5)

    printf("Popped: %d\n", pop());   // 30
    printf("Popped: %d\n", pop());   // 20
    printf("Popped: %d\n", pop());   // 10
    printf("Popped: %d\n", pop());  
    printf("Popped: %d\n", pop());  


    return 0;
}