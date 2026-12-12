int len(struct node*h){
    if (h==NULL){
        return -1;
    }
    int c=0;
    struct node* temp=h;
    while (temp->next !=NULL){
        temp=temp->next;
        c++;
    }

    return c;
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

void getNth(struct node*h,int n){

    if (n==0){
        printf("%d",h->data);
        return;
    }
    if(h==NULL){
        printf("la lista esta vacia");
        return;
    }
    if(n<0){
        n=len(h)+1+n;
    }
    if(n<0||n>len(h)){
        n=len(h);
    }
    int c=0;

    struct node*t=h;
    while(c<n){
        t=t->next;
        c++;
    }
    printf("%d",t->data);
}