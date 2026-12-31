package LinkedList;
//   Add 2 Numbers
public class Video5 {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2){ // TC -> O(max(l1, l2), SC -> O(max(l1, l2)
        ListNode temp1 = l1 ;
        ListNode temp2 = l2 ;
        ListNode dummy = new ListNode(-1) ;
        ListNode tail = dummy ;
        int carry = 0 ;
        while(temp1 != null || temp2 != null){
            int sum = carry ;
            if (temp1 != null){
                sum += temp1.val ;
                temp1 = temp1.next ;
            }
            if (temp2 != null){
                sum += temp2.val ;
                temp2 = temp2.next ;
            }
            ListNode newNode = new ListNode(sum % 10) ;
            carry = sum / 10 ;
            tail.next = newNode ;
            tail = newNode ;
        }
        if (carry != 0){
            ListNode newNode = new ListNode(carry) ;
            tail.next = newNode ;
            tail = tail.next ;
        }
        return dummy.next ;
    }
}
