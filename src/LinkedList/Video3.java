package LinkedList;

public class Video3 {
    public ListNode convertArr2DLL(int[] nums){
        if (nums.length == 0) return null ;
        ListNode head = new ListNode(nums[0]) ;
        head.prev = null ;
        ListNode temp = head ;
        for (int i = 1; i < nums.length; i++) {
            ListNode newNode = new ListNode(nums[i]) ;
            temp.next = newNode ;
            newNode.prev = temp ;
            temp = newNode ;
        }
        return head ;
    }

    public ListNode deleteHead(ListNode head) {
        if (head == null || head.next == null) return null;
        ListNode prev = head;
        head = head.next;
        head.prev = null;
        prev.next = null;
        return head;
    }

    public ListNode deleteTail(ListNode head) {
        if (head == null || head.next == null) return null;
        ListNode temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        ListNode tail = temp.next;
        temp.next = null;
        tail.prev = null;
        return head;
    }

    public ListNode deleteKth(ListNode head, int k) {
        if (head == null || k < 0) return head;
        if (k == 1) {
            deleteHead(head) ;
        }
        ListNode temp = head;
        int count = 1;
        while (temp != null && count < k) {
            temp = temp.next;
            count++;
        }
        if (temp == null) return head ;
        if (temp.next == null) {
            return deleteTail(head);
        }

        ListNode prev = temp.prev;
        ListNode next = temp.next;

        prev.next = next;
        next.prev = prev;

        temp.next = null;
        temp.prev = null;

        return head;
    }
    public ListNode deleteBefore(ListNode head, ListNode node) {
        if (head == null || node == null || node.prev == null) {
            return head;
        }

        ListNode toDelete = node.prev;
        ListNode prev = toDelete.prev;

        // If the node to delete is the head
        if (prev == null) {
            head = node;
            node.prev = null;
        } else {
            prev.next = node;
            node.prev = prev;
        }

        // Disconnect the deleted node
        toDelete.next = null;
        toDelete.prev = null;

        return head;
    }
    public ListNode insertHead(ListNode head, int value) {
        ListNode newNode = new ListNode(value);

        if (head == null) {
            return newNode;
        }

        newNode.next = head;
        head.prev = newNode;

        return newNode;
    }
    public ListNode insertTail(ListNode head, int value) {
        ListNode newNode = new ListNode(value);

        if (head == null) {
            return newNode;
        }

        ListNode temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.prev = temp;

        return head;
    }
    public ListNode insertKth(ListNode head, int value, int k) {
        if (k <= 0) return head;

        if (k == 1) {
            return insertHead(head, value);
        }

        ListNode temp = head;
        int count = 1;

        while (temp != null && count < k - 1) {
            temp = temp.next;
            count++;
        }

        // Invalid position
        if (temp == null) return head;

        ListNode newNode = new ListNode(value);

        newNode.next = temp.next;
        newNode.prev = temp;

        if (temp.next != null) {
            temp.next.prev = newNode;
        }

        temp.next = newNode;

        return head;
    }
    public ListNode insertBefore(ListNode head, ListNode node, int value) {
        if (node == null) return head;

        ListNode newNode = new ListNode(value);

        newNode.next = node;
        newNode.prev = node.prev;

        if (node.prev != null) {
            node.prev.next = newNode;
        } else {
            head = newNode;
        }

        node.prev = newNode;

        return head;
    }
}
