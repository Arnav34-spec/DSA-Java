package LinkedList;

public class Video9 {
    public ListNode reverseList(ListNode head) { // TC - > O(N), SC -> O(1)
        if (head == null || head.next == null) return head ;
        ListNode temp = head ;
        ListNode prev = null ;
        ListNode front ;
        while(temp != null){
            front = temp.next ;
            temp.next = prev ;
            prev = temp ;
            temp = front ;
        }
        return prev ;
    }
}
