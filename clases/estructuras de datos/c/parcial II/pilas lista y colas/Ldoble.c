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

void insetAfter(struct DNode* node, int value){

    if(node ==NULL){
        return;
    }

    struct DNode* nuevo =(struct DNode*)malloc(sizeof(struct DNode));
    struct DNode* final = node->next;

    nuevo->data=value;
    nuevo->prev =NULL;
    nuevo->next=NULL;
    node->next=nuevo;
    nuevo->prev=node,
    nuevo->next=final;


    if(final !=NULL){
        final->prev=nuevo;
    }
    
}


void printreverse(struct DNode * H){
    struct DNode* last;
    while(H!=NULL){
        last=H;
        H=H->next;
    }
    while(last != NULL){
        printf("%d ->",last->data);
        last=last->prev;
    }
    printf("NULL\n");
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

void pushE(struct DNode** H,int nv){
    struct DNode * nuevo=(struct DNode *)malloc(sizeof(struct DNode));
    nuevo->data=nv;
    nuevo->prev=NULL;
    nuevo->next=NULL;
    if((*H)==NULL){
        *H=nuevo;
        return;
    }
    struct DNode* temp=*H;

    while(temp->next != NULL){
        temp=temp->next;
    }
    temp->next=nuevo;
    nuevo->prev=temp;

}

int len(struct DNode *H){
    int c=0;
    if(H==NULL){
        printf("lista vacia");
        return -1;
    }
    struct DNode* alfa= H;

    while(alfa->next !=NULL){
        alfa=alfa->next;
        c++;
    }
    return c;

}


void delate(struct DNode ** H,int n){
    struct DNode* A=*H;
    if((*H)==NULL){
        printf("lista vacia");
        return;
    }
    if(n==0){
        struct DNode* temp=*H;
        *H=temp->next;
        if((*H)!=NULL){
            (*H)->prev=NULL;
        }
        free(temp);
        return;
    }
    if (n<0){
        n=len(*H)+1+n;
    }
    if (n<0 || n>len(*H)){
        printf("indice muy grande");
        return;
    }
    int c=0;
    while(c<n && A!=NULL){
        A=A->next;
        c++;
    }

    if(A==NULL) return;

    if(A->prev !=NULL){
        A->prev->next=A->next;
    }

    if(A->next !=NULL){
        A->next->prev=A->prev;
    }

    free(A);
}

int main() {
    struct DNode* head = NULL;

    printf("==========================================\n");
    printf(" 1. CONSTRUYENDO LA LISTA (append / pushE)\n");
    printf("==========================================\n");
    // Insertamos al final para que queden ordenados
    pushE(&head, 10);
    pushE(&head, 20);
    pushE(&head, 30);
    pushE(&head, 40);
    pushE(&head, 50);
    
    printf("Lista creada (esperado: 10, 20, 30, 40, 50):\n");
    printDList(head);


    printf("==========================================\n");
    printf(" 2. IMPRIMIR SOLO EN REVERSA\n");
    printf("==========================================\n");
    printreverse(head);


    printf("==========================================\n");
    printf(" 3. INSERCIÓN AL INICIO (pushD)\n");
    printf("==========================================\n");
    pushD(&head, 5);
    printf("Insertamos el 5 al inicio:\n");
    printDList(head);


    printf("==========================================\n");
    printf(" 4. ELIMINACIÓN POR ÍNDICE (delate)\n");
    printf("==========================================\n");
    
    printf("-> Eliminando indice 0 (el 5):\n");
    delate(&head, 0);
    printDList(head);

    printf("-> Eliminando indice 2 (el 30):\n");
    delate(&head, 2);
    printDList(head);

    printf("-> Eliminando el ULTIMO nodo (indice -1, el 50):\n");
    delate(&head, -1);
    printDList(head);

    printf("-> Intentando eliminar un indice fuera de rango (10):\n");
    delate(&head, 10);
    printDList(head);


    printf("==========================================\n");
    printf(" 5. VACIANDO LA LISTA POR COMPLETO\n");
    printf("==========================================\n");
    // Eliminamos siempre el índice 0 hasta que quede vacía
    while (head != NULL) {
        printf("-> Quedan %d elementos (len max = %d). Eliminando cabeza...\n", len(head)+1, len(head));
        delate(&head, 0);
    }
    printf("Lista final:\n");
    printDList(head);


    printf("==========================================\n");
    printf(" 6. PRUEBA DE SEGURIDAD CON LISTA VACIA\n");
    printf("==========================================\n");
    printf("-> Intentando eliminar en una lista vacia:\n");
    delate(&head, 0); // Debería avisar, no crashear

    return 0;
}