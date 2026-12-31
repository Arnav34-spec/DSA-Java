package LinkedList;
//    Sort a LL of 0, 1 and 2
public class Video7 {
    public ListNode sortList(ListNode head){ // TC - > O(N), SC -> O(1)
        ListNode dummyZero = new ListNode(-1) ;
        ListNode dummyOne = new ListNode(-1) ;
        ListNode dummyTwo = new ListNode(-1) ;
        ListNode zero = dummyZero ;
        ListNode one = dummyOne ;
        ListNode two = dummyTwo ;
        ListNode temp = head ;
        while (temp != null){
            if (temp.val == 0){
                zero.next = temp ;
                zero = temp ;
            } else if (temp.val == 1) {
                one.next = temp ;
                one = temp ;
            }
            else {
                two.next = temp ;
                two = temp ;
            }
            temp = temp.next ;
        }
        zero.next = dummyOne.next ;
        one.next = dummyTwo.next ;
        two.next = null ;
        return dummyZero.next ;
    }
}
