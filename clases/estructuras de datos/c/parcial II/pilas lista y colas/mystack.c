#include <stdio.h>
#include <stdlib.h>

int *stack;
int top=-1;
int capacity=5;

void begining(){
    stack=(int*)malloc(capacity*sizeof(int));
}

void push(int x){
    if (top==capacity-1){
        capacity*=2;
        int *new_stack=(int *)realloc(stack,capacity*sizeof(int));

        if(new_stack==NULL){
            printf("Error: there arent enought memory\n");
            return;
        }
        stack=new_stack;
        printf("[Info] redimensionated stack to capacity %d\n",capacity);
    }
    stack[++top]=x;
}

int pop(){
    if(top==-1){
        printf("Stack Underflow!\n");
        return-1;
    }
    return stack[top--];
}

int main(){
    begining();

    for(int i=1;i<=12;i++){
        push(i);
    }
    printf("take out all elements:\n");
    while(top!=-1){
        printf("%d ",pop());
    }
    printf("\n");
    free(stack);
    return 0;
}