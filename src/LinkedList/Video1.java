package LinkedList;

public class Video1 {
    ListNode convertArr2LL(int[] nums){ // TC -> O(N), SC -> O(1)
        if (nums.length == 0) return null ;
        ListNode head = new ListNode(nums[0]) ;
        ListNode temp = head ;
        for (int i = 1; i < nums.length; i++) {
            ListNode newNode = new ListNode(nums[i]) ;
            temp.next = newNode ;
            temp = temp.next ;
        }
        return head ;
    }
    public int length(ListNode head){ // TC -> O(N), SC -> O(1)
        int count = 0 ;
        if (head == null) return 0 ;
        ListNode temp = head ;
        while (temp != null){
            count++ ;
            temp = temp.next ;
        }
        return count ;
    }
    public boolean search(ListNode head, int target){ // TC -> O(N), SC -> O(1)
        if (head == null) return false ;
        ListNode temp = head ;
        while (temp != null){
            if (temp.value == target) return true ;
            temp = temp.next ;
        }
        return false ;
    }
    public ListNode delete(ListNode head, int target){ // TC -> O(N), SC -> O(1)
        if (head == null) return null ;
        ListNode temp = head ;
        if (head.value == target){
            head = head.next ;
            return head ;
        }
        while (temp.next != null) {
            if (temp.next.value == target){
                temp.next = temp.next.next ;
                break;
            }
            temp = temp.next ;
        }
        return head ;
    }
}
