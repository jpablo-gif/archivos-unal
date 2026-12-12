#include <stdio.h>

int main(void) {
    int var = 10;

    // Ponteiro para int
    int *ptr1 = &var;

    // Ponteiro para ponteiro (ponteiro duplo)
    int **ptr2 = &ptr1;

    // Acessando valores pelos três níveis
    printf("var:   %d\n", var);
    printf("*ptr1: %d\n", *ptr1);
    printf("**ptr2: %d\n", **ptr2);   // <-- faltava \n

    // Exibindo endereços
    printf("ptr1:  %p\n", (void *)ptr1);   // <-- cast para void*
    printf("*ptr2: %p\n", (void *)*ptr2);  // <-- cast para void*
    printf("ptr2:  %p\n", (void *)ptr2);   // <-- cast para void* e \n

    return 0;
}