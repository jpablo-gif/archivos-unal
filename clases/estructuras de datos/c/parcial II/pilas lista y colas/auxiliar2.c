#include <stdio.h>
#include <stdlib.h>

// ---- Definición del nodo con puntero al anterior y al siguiente ----
struct DNode {
    int data;
    struct DNode* prev;
    struct DNode* next;
};

// ---- Recorre la lista hacia adelante y luego hacia atrás ----
void printDList(struct DNode* node) {
    struct DNode* last;

    printf("Forward: ");
    while (node != NULL) {
        printf("%d -> ", node->data);
        last = node;          // se guarda el último nodo visitado
        node = node->next;
    }
    printf("NULL\n");

    printf("Backward: ");
    while (last != NULL) {
        printf("%d -> ", last->data);
        last = last->prev;    // ahora se recorre en sentido inverso
    }
    printf("NULL\n");
}

void delateValueD(struct DNode** H,int value){

    if((*H)==NULL){
        printf("valor no existente");
        return;
    }

    struct DNode* temp=*H;

    while(temp != NULL && temp->data != value){
        temp=temp->next;
    }

    if(temp==NULL){
        printf("valor no existente");
        return;
    }

    if (temp->prev != NULL){
        temp->prev->next=temp->next;
    }else{
        *H=temp->next;
    }

    if (temp->next != NULL){
        temp->next->prev=temp->prev;
    }

    free(temp);

}

// ---- Inserta un nuevo nodo al inicio de la lista doble ----
void pushD(struct DNode** head_ref, int new_data) {
    struct DNode* new_node = (struct DNode*)malloc(sizeof(struct DNode));
    new_node->data = new_data;
    new_node->prev = NULL;          // será la nueva cabeza, no tiene anterior
    new_node->next = *head_ref;     // apunta a la antigua cabeza

    if (*head_ref != NULL)
        (*head_ref)->prev = new_node;  // la antigua cabeza ahora apunta hacia atrás al nuevo nodo

    *head_ref = new_node;           // el nuevo nodo pasa a ser la cabeza
}

int main() {
    struct DNode* head = NULL;
    struct DNode* second = NULL;
    struct DNode* third = NULL;

    head = (struct DNode*)malloc(sizeof(struct DNode));
    second = (struct DNode*)malloc(sizeof(struct DNode));
    third = (struct DNode*)malloc(sizeof(struct DNode));

    // enlazar manualmente en ambas direcciones
    head->data = 10;   head->prev = NULL; head->next = second;
    second->data = 20; second->prev = head; second->next = third;
    third->data = 30;  third->prev = second; third->next = NULL;

    printDList(head);

    pushD(&head, 5);
    printDList(head);

    return 0;
}