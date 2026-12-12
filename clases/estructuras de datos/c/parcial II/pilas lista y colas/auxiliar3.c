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
