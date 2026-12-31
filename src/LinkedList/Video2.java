package LinkedList;
//    Design LinkedList
public class Video2 {
    ListNode head ;
    public Video2() {
        head = null ;
    }

    public int get(int index) {
        int count = 0 ;
        if (index < 0) return -1 ;
        ListNode temp = head ;
        while (temp != null){
            if (count == index){
                return temp.value ;
            }
            temp = temp.next ;
            count++ ;
        }
        return -1 ;
    }

    public void addAtHead(int val) {
        ListNode newHead = new ListNode(val) ;
        newHead.next = head ;
        head = newHead ;
    }

    public void addAtTail(int val) {
        ListNode newNode = new ListNode(val) ;
        if (head == null) {
            head = newNode ;
            return;
        }
        ListNode temp = head ;
        while (temp.next != null){
            temp = temp.next ;
        }
        temp.next = newNode ;
    }

    public void addAtIndex(int index, int val) {
        int count = 0 ;
        ListNode temp = head ;
        if (index == 0){
            addAtHead(val);
            return;
        }
        if (index < 0) return;
        while(temp != null){
            if (count == index - 1){
                ListNode newNode = new ListNode(val) ;
                newNode.next = temp.next ;
                temp.next = newNode ;
                return;
            }
            temp = temp.next ;
            count++ ;
        }
        if (count == index) addAtTail(val);
    }

    public void deleteAtIndex(int index) {
        if (head == null || index < 0) return;
        if (index == 0 ){
            head = head.next ;
            return;
        }
        int count = 0 ;
        ListNode temp = head ;
        while (temp != null){
            if (temp.next != null && count == index - 1){
                temp.next = temp.next.next ;
                return;
            }
            temp = temp.next ;
            count++ ;
        }
    }
}
/*
Complexity
Method	Time complexity
get()	O(n)
addAtHead()	O(1)
addAtTail()	O(n)
addAtIndex()	O(n)
deleteAtIndex()	O(n)
 */