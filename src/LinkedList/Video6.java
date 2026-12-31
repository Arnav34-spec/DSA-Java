package LinkedList;
//   Odd Even Linked List
public class Video6 {
    public ListNode oddEvenList(ListNode head){ // TC - > O(N), SC -> O(1)
        if (head == null || head.next == null) return head ;
        ListNode odd = head ;
        ListNode even = head.next ;
        ListNode evenHead = even ;
        while (even != null && even.next != null){
            odd.next = odd.next.next ;
            odd = odd.next ;

            even.next = even.next.next ;
            even = even.next ;
        }
        odd.next = evenHead ;
        return head ;
    }
}
