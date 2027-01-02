package LinkedList;
//  Find Length of cycle in LL
public class Video15 {
    public int countNodesInLoop(ListNode head){ // TC - > O(N), SC -> O(1)
        ListNode slow = head ;
        ListNode fast = head ;
        while (fast != null && fast.next != null){
            slow = slow.next ;
            fast = fast.next.next ;
            if (slow == fast){
                break;
            }
        }
        if (slow != fast) return 0 ;
        fast = head ;
        while (slow != fast){
            slow = slow.next ;
            fast = fast.next ;
        }
        int length = 0 ;
        while (true){
            length++ ;
            slow = slow.next ;
            if (slow == fast) break;
        }
        return length ;
    }
}
