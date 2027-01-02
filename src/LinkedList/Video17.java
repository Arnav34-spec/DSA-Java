package LinkedList;
//   Find starting point of cycle
public class Video17 {
    public ListNode detectCycle(ListNode head){ // TC - > O(N), SC -> O(1)
        if (head == null || head.next == null) return null ;
        ListNode slow = head ;
        ListNode fast = head ;
        while (fast != null && fast.next != null){
            slow = slow.next ;
            fast = fast.next.next ;
            if (slow == fast){
                break;
            }
        }
        if (slow != fast) return null ;
        fast = head ;
        while (slow != fast){
            slow = slow.next ;
            fast = fast.next ;
        }
       return slow ;
    }
}
