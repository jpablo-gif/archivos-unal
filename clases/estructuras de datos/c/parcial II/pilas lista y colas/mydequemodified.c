#include <stdio.h>
#include <stdlib.h>

int *q;
int front=0;
int rear=-1;
int size=0;
int capacity=5;


void begining(){
    q=(int*)malloc(capacity*sizeof(int));
}
int isFull(){
    return size==capacity;
}
int isEmpty(){
    return size==0;
}

void redimensionar(){
    int new_capacity=capacity*2;
    int *new_q=(int*)malloc(new_capacity*sizeof(int));

    if(new_q==NULL){
        printf("no hay suficiente memoria \n");
        return;
    }

    for(int i=0; i<size;i++){
        new_q[i]=q[(front+i)%capacity];
    }

    free(q);
    q=new_q;
    capacity=new_capacity;

    front=0;
    rear= size-1;
}

void enqueue(int x){
    if(isFull()){

        redimensionar();
    }
    rear = (rear+1)%capacity;
    q[rear]=x;
    size++;
}

int dequeue(){
    if(isEmpty()){
        printf("Queue Empty \n");
        return -1;
    }
    int val = q[front];
    front=(front+1)%capacity;
    size--;
    return val;
}

int main(){
    begining();

    enqueue(10);
    enqueue(20);
    enqueue(30);
    dequeue(); // Saca el 10 (ahora front está en la posición 1)
    dequeue(); // Saca el 20 (ahora front está en la posición 2)
    
    // Encolamos más de lo que cabe (dispara el redimensionamiento)
    enqueue(40);
    enqueue(50);
    enqueue(60);
    enqueue(70); // ¡Aquí se duplica a capacidad 10!

    while(!isEmpty()){
        printf("Dequeued: %d \n",dequeue());
    }

    free(q);
    return 0;

}