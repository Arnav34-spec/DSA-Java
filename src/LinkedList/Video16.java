package LinkedList;
//    Delete Middle Node
public class Video16 {
    public ListNode deleteMiddle(ListNode head){  // TC - > O(N), SC -> O(1)
        if (head == null || head.next == null) return null ;
        ListNode dummy = new ListNode(-1) ;
        dummy.next = head ;
        ListNode slow = dummy ;
        ListNode fast = head ;
        while (fast != null && fast.next != null){
            slow = slow.next ;
            fast = fast.next.next ;
        }
        slow.next = slow.next.next ;
        return head ;
    }
}
