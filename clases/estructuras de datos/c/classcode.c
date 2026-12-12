#include <stdio.h>
#include <stdlib.h>

// ---- Definición del nodo ----
struct Node {
    int data;
    struct Node* next;
};

// ---- Recorre la lista desde 'head' e imprime cada dato ----
void printList(struct Node* head) {
    struct Node* temp = head;
    while (temp != NULL) {
        printf("%d -> ", temp->data);
        temp = temp->next;
    }
    printf("NULL\n");
}

// ---- Inserta un nuevo nodo al inicio de la lista ----
// Recibe un puntero al puntero 'head' para poder cambiar
// cuál es la cabeza de la lista desde fuera de main().
void push(struct Node** head_ref, int new_data) {
    struct Node* new_node = (struct Node*)malloc(sizeof(struct Node));
    new_node->data = new_data;
    new_node->next = *head_ref;   // el nuevo nodo apunta a la antigua cabeza
    *head_ref = new_node;         // el nuevo nodo pasa a ser la cabeza
}

int main() {
    struct Node* head = NULL;
    struct Node* second = NULL;
    struct Node* third = NULL;

    // reservar memoria para cada nodo
    head = (struct Node*)malloc(sizeof(struct Node));
    second = (struct Node*)malloc(sizeof(struct Node));
    third = (struct Node*)malloc(sizeof(struct Node));

    // enlazar manualmente: head -> second -> third -> NULL
    head->data = 10;   head->next = second;
    second->data = 20; second->next = third;
    third->data = 30;  third->next = NULL;

    printList(head);   // 10 -> 20 -> 30 -> NULL

    push(&head, 5);     // insertar 5 al inicio
    printList(head);    // 5 -> 10 -> 20 -> 30 -> NULL
    push(&head,2);
    push(&third,52);
    printList(head);

    return 0;
}