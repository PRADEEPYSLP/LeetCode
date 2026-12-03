//Delete a middle node of Linked List
/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
struct ListNode* deleteMiddle(struct ListNode* head) {
    
        struct ListNode *temp=head,*pre=NULL;
        int cn=0,i=0;
        while(temp!=NULL)
        {
            cn++;
            temp=temp->next;

        }
        temp=head;
        int mid=cn/2;
        while(i<mid)
        {
            pre=temp;
            temp=temp->next;
            i++;
        }
        if(temp==head)
        {
            return NULL;
        }
        pre->next=temp->next;
        free(temp);
        return head;


}
