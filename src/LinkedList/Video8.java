package LinkedList;
//    Remove Nth Node from the end
public class Video8 {
    public ListNode removeNthFromEnd(ListNode head, int n) { // TC - > O(N), SC -> O(1)
        int count = 0 ;
        if (head == null) return null ;
        ListNode temp = head ;
        while (temp != null){
            count++ ;
            temp = temp.next ;
        }
        if (count == n){
            head = head.next ;
            return head ;
        }
        int steps = count - n ;
        temp = head ;
        while (steps > 1){
            steps-- ;
            temp = temp.next ;
        }
        temp.next = temp.next.next ;
        return head ;
    }
}
