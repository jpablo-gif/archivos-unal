#include <stdio.h>
#define MAX 5

int q[MAX];
int front = 0;
int rear = -1;
int size = 0;   // cantidad actual de elementos en la cola

// ---- Verifica si la cola está llena ----
int isFull() {
    return size == MAX;
}

// ---- Verifica si la cola está vacía ----
int isEmpty() {
    return size == 0;
}

// ---- Agregar un elemento al final de la cola ----
void enqueue(int x) {
    if (isFull()) {
        printf("Queue Full! No se puede encolar %d\n", x);
        return;
    }
    rear = (rear + 1) % MAX;   // avanza 'rear' y da la vuelta si llega al final
    q[rear] = x;
    size++;
}

// ---- Quitar y devolver el elemento del frente de la cola ----
int dequeue() {
    if (isEmpty()) {
        printf("Queue Empty! No hay elementos para desencolar\n");
        return -1;   // valor centinela que indica fallo
    }
    int val = q[front];
    front = (front + 1) % MAX;  // avanza 'front' y da la vuelta si llega al final
    size--;
    return val;
}

int main() {
    enqueue(10);
    enqueue(20);
    enqueue(30);

    printf("Dequeued: %d\n", dequeue());   // 10
    printf("Dequeued: %d\n", dequeue());   // 20

    enqueue(40);
    enqueue(50);
    enqueue(60);   // aquí 'rear' ya dio la vuelta dentro del arreglo

    while (!isEmpty()) {
        printf("Dequeued: %d\n", dequeue());
    }

    dequeue();  // cola vacía: dispara el mensaje de Queue Empty

    return 0;
}