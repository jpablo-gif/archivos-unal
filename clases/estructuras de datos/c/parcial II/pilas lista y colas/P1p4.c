#include <stdio.h>
#include <stdlib.h>

// Estructura del nodo
struct nodo {
    int data;
    struct nodo* next;
};

// ---------------------------------------------------------
// Función para imprimir la lista (para ver qué pasa)
// ---------------------------------------------------------
void printList(struct nodo* head) {
    struct nodo* temp = head;
    while (temp != NULL) {
        printf("%d -> ", temp->data);
        temp = temp->next;
    }
    printf("NULL\n");
}

// ---------------------------------------------------------
// Función para insertar al final (para armar la lista rápido)
// ---------------------------------------------------------
void append(struct nodo** head_ref, int new_data) {
    struct nodo* new_node = (struct nodo*)malloc(sizeof(struct nodo));
    new_node->data = new_data;
    new_node->next = NULL;

    if (*head_ref == NULL) {
        *head_ref = new_node;
        return;
    }

    struct nodo* last = *head_ref;
    while (last->next != NULL) {
        last = last->next;
    }
    last->next = new_node;
}

// ---------------------------------------------------------
// TU FUNCIÓN: Eliminar por valor
// ---------------------------------------------------------
void deleteNode(struct nodo** head_ref, int value) {
    struct nodo* temp = *head_ref;
    

    // Caso 1: Lista vacía
    if (temp == NULL) return;

    // Caso 2: El valor está en la cabeza
    if (temp->data == value) {
        *head_ref = temp->next; 
        free(temp);             
        return;
    }

    // Caso 3: Buscar en el resto de la lista
    while (temp != NULL && temp->data != value) {
        temp = temp->next;      
    }

    // Si no se encontró
    if (temp == NULL) {
        printf("   [!] El valor %d no estaba en la lista.\n", value);
        return; 
    }

    // Puenteo y liberación
    free(temp); 
}


// ---------------------------------------------------------
// MAIN: Zona de pruebas
// ---------------------------------------------------------
int main() {
    struct nodo* head = NULL;

    // Armamos la lista: 1 -> 2 -> 3 -> 4 -> 5
    printf("--- Construyendo la lista ---\n");
    append(&head, 1);
    append(&head, 2);
    append(&head, 3);
    append(&head, 4);
    append(&head, 5);
    
    printf("Lista original:      ");
    printList(head);
    printf("\n");

    // PRUEBA 1: Eliminar en el medio (el 3) -> O(n)
    printf("--- Prueba 1: Eliminar el 3 (Caso promedio / Peor caso) ---\n");
    deleteNode(&head, 3);
    printf("Lista despues:       ");
    printList(head);
    printf("\n");

    // PRUEBA 2: Eliminar la cabeza (el 1) -> O(1) (Mejor caso)
    printf("--- Prueba 2: Eliminar la cabeza (el 1) (Mejor caso) ---\n");
    deleteNode(&head, 1);
    printf("Lista despues:       ");
    printList(head);
    printf("\n");

    // PRUEBA 3: Eliminar el último (el 5) -> O(n) (Peor caso)
    printf("--- Prueba 3: Eliminar el ultimo (el 5) ---\n");
    deleteNode(&head, 5);
    printf("Lista despues:       ");
    printList(head);
    printf("\n");

    // PRUEBA 4: Intentar eliminar un valor que no existe (el 99)
    printf("--- Prueba 4: Eliminar un valor inexistente (el 99) ---\n");
    deleteNode(&head, 99);
    printf("Lista despues:       ");
    printList(head);
    printf("\n");

    // PRUEBA 5: Vaciar la lista por completo
    printf("--- Prueba 5: Vaciar la lista ---\n");
    deleteNode(&head, 2);
    deleteNode(&head, 4);
    printf("Lista despues:       ");
    printList(head);
    printf("\n");

    // PRUEBA 6: Intentar eliminar en una lista vacia
    printf("--- Prueba 6: Eliminar en lista vacia ---\n");
    deleteNode(&head, 10);
    printf("Lista despues:       ");
    printList(head);

    return 0;
}