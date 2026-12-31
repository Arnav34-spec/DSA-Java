package LinkedList;
//    Reverse a DLL
public class Video4 {
    public ListNode reverseDLL(ListNode head){ // TC -> O(N), SC -> O(1)
        if (head == null || head.next == null) return head ;
        ListNode temp = head ;
        ListNode prev = null ;
        ListNode front ;
        while(temp != null){
            front = temp.next ;
            temp.next = prev ;
            temp.prev = front ;
            prev = temp ;
            temp = front ;
        }
        return prev ;
    }
}
