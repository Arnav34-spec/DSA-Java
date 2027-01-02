package LinkedList;
// Detect if LL has a cycle
public class Video14 {
    public boolean hasCycle(ListNode head){ // TC - > O(N), SC -> O(1)
        ListNode slow = head ;
        ListNode fast = head ;
        while (fast != null && fast.next != null){
            slow = slow.next ;
            fast = fast.next.next ;
            if (slow == fast){
                return true ;
            }
        }
        return false ;
    }
}
