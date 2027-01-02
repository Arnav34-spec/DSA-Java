package LinkedList;
// Find intersection node
public class Video12 {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB){ // TC - > O(N), SC -> O(1)
        int count1 = 0 ;
        int count2 = 0 ;
        ListNode temp1 = headA ;
        ListNode temp2 = headB ;
        while (temp1 != null || temp2 != null){
            if (temp1 != null){
                count1++ ;
                temp1 = temp1.next ;
            }
            if (temp2 != null){
                count2++ ;
                temp2 = temp2.next ;
            }
        }
        temp1 = headA ;
        temp2 = headB ;
        if (count1 > count2){
            int steps = count1 - count2 ;
            while (steps > 0){
                steps-- ;
                temp1 = temp1.next ;
            }
        }
        else {
            int steps = count2 - count1 ;
            while (steps > 0){
                steps-- ;
                temp2 = temp2.next ;
            }
        }
        while (temp1 != null && temp2 != null){
            if (temp1 == temp2) return temp1 ;
            temp1 = temp1.next ;
            temp2 = temp2.next ;
        }
        return null ;
    }
}
