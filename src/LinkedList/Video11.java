package LinkedList;
//    Add 1 to a Number represented by a LL
public class Video11 {
    public ListNode addOne(ListNode head){ // TC - > O(N), SC -> O(1)
        if (head == null){
            ListNode newNode = new ListNode(1) ;
            return newNode ;
        }
        ListNode temp = head ;
        ListNode prev = null ;
        ListNode front ;
        while (temp != null){
            front = temp.next ;
            temp.next = prev ;
            prev = temp ;
            temp = front ;
        }
        temp = prev ;
        int carry = 1 ;
        while (temp != null){
            if (temp.val + carry <= 9){
                temp.val += carry ;
                break;
            }
            else {
                temp.val = 0 ;
                if (temp.next == null){
                    ListNode newNode = new ListNode(1) ;
                    temp.next = newNode ;
                }
            }
            temp = temp.next ;
        }
        temp = prev ;
        prev = null ;
        while (temp != null){
            front = temp.next ;
            temp.next = prev ;
            prev = temp ;
            temp = front ;
        }
        return prev ;
    }
}
