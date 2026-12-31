package LinkedList;
//    Check if LinkedList is Palindrome
public class Video10 {
    public boolean isPalindrome(ListNode head){ // TC - > O(N), SC -> O(1)
        ListNode dummy = new ListNode(-1) ;
        dummy.next = head ;
        ListNode slow = dummy ;
        ListNode fast = head ;
        while (fast != null && fast.next != null){
            slow = slow.next ;
            fast = fast.next.next ;
        }
        ListNode temp = slow.next;
        slow.next = null ;
        ListNode prev = null ;
        ListNode front ;
        while(temp != null){
            front = temp.next ;
            temp.next = prev ;
            prev = temp ;
            temp = front ;
        }
        temp = prev ;
        ListNode temp1 = head ;
        while (temp1 != null && temp != null){
            if (temp.val != temp1.val){
                return false ;
            }
            temp = temp.next ;
            temp1 = temp1.next ;
        }
        return true ;
    }
}
