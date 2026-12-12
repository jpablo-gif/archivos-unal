struct Lista{
    struct DNode* H;
    struct DNode* T;
}

void insertf(struct Lista *l,int value){

    struct DNode* nuevo=(struct DNode*)malloc(sizeof(struct DNode));
    nuevo->data=value;
    nuevo->prev=NULL;
    nuevo->next=NULL;

    if(l->H==NULL){
        l->H=nuevo;
        l->T=nuevo;
        return;
    }

    l->T->next=nuevo;//la cola apunta a nuevo
    nuevo->prev=l->T;//que nodo en previo apunte a la cola

    l->T=nuevo; //la cola de la lista es nuevo
    
}