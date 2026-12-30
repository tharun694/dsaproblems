//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package LinkedList;

import java.util.Objects;

public class SingleLinkedList {
    ListNode head;
    ListNode tail;
    int size = 0;

    public SingleLinkedList() {
        super();
    }

    void insertion1(int value) {
        ListNode node = new ListNode(value);
        node.next = this.head;
        this.head = node;
        if (this.tail == null) {
            this.tail = this.head;
        }

        ++this.size;
    }

    void insertionLast(int value) {
        if (this.tail != null) {
            ListNode node = new ListNode(value);
            this.tail.next = node;
            this.tail = node;
            ++this.size;
        }
    }

    public ListNode sortList(ListNode head) {
        if (head != null && head.next != null) {
            ListNode mid = this.getMid(head);
            ListNode left = this.sortList(head);
            ListNode right = this.sortList(mid);
            return this.merge(left, right);
        } else {
            return head;
        }
    }

    ListNode merge(ListNode list1, ListNode list2) {
        ListNode temp = new ListNode();
        ListNode tail = temp;

        while(list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                tail.next = list1;
                list1 = list1.next;
                tail = tail.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
                tail = tail.next;
            }
        }

        tail.next = list1 != null ? list1 : list2;
        return temp.next;
    }

    ListNode getMid(ListNode head) {
        ListNode midprev;
        for(midprev = null; head != null && head.next != null; head = head.next.next) {
            midprev = midprev == null ? head : midprev.next;
        }

        ListNode mid = midprev.next;
        midprev.next = null;
        return mid;
    }

    void reverse(ListNode node) {
        if (node.next == null) {
            this.head = this.tail;
        } else {
            this.reverse(node.next);
            this.tail.next = node;
            this.tail = node;
            this.tail = this.tail.next;
        }
    }

    void display() {
        for(ListNode temp = this.head; temp != null; temp = temp.next) {
            System.out.print(temp.val + "-> ");
        }

    }

    public ListNode GetMid(ListNode head) {
        ListNode f = head;

        ListNode s;
        for(s = head; f != null && f.next != null; f = f.next.next) {
            s = s.next;
        }

        return s;
    }

    public ListNode reversenode(ListNode mid) {
        ListNode prev = null;
        ListNode present = mid;
        ListNode next = mid.next;

        while(present != null) {
            present.next = prev;
            prev = present;
            present = next;
            if (next != null) {
                next = next.next;
            }
        }

        return prev;
    }

    public boolean isPalindrome(ListNode head) {
        ListNode start = head;
        ListNode mid = this.GetMid(head);
        ListNode rereverse = this.reversenode(mid);

        ListNode midHead;
        for(midHead = rereverse; midHead != null && start != null && start.val == midHead.val; midHead = midHead.next) {
            start = start.next;
        }

        this.reversenode(rereverse);
        return midHead == null || start != null;
    }

    public ListNode oddEvenList(ListNode head) {
        if (head != null && head.next != null && head.next.next != null) {
            ListNode f = head;
            ListNode s = head.next;

            ListNode temp;
            for(temp = s; s != null && s.next != null; s = s.next) {
                f.next = s.next;
                f = f.next;
                s.next = f.next;
            }

            f.next = temp;
            return head;
        } else {
            return head;
        }
    }

    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode pos = head;

        int length;
        for(length = 0; pos != null; pos = pos.next) {
            ++length;
        }

        if (head.next == null && length - n == 0) {
            head = null;
        } else if (length - n == 0) {
            ListNode delete = head.next;
            return delete;
        }

        int remove = length - n - 1;
        ListNode temp = head;

        for(int i = 0; i < remove; ++i) {
            temp = temp.next;
        }

        if (remove > 0) {
            temp.next = temp.next.next;
        }

        return head;
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode head = new ListNode(0);
        ListNode temp = head;
        int rem = 0;
        int val1 = 0;
        int val2 = 0;

        while(l1 != null || l2 != null) {
            if (l1 != null) {
                val1 = l1.val;
            }

            if (l2 != null) {
                val2 = l2.val;
            }

            rem += val1 + val2;
            val1 = 0;
            val2 = 0;
            temp.next = new ListNode(rem % 10);
            temp = temp.next;
            rem /= 10;
            if (l1 != null) {
                l1 = l1.next;
            }

            if (l2 != null) {
                l2 = l2.next;
            }
        }

        if (rem != 0) {
            new ListNode(rem % 10);
        }

        return head.next;
    }

    public class ListNode {
        int val;
        ListNode next;

        public ListNode(ListNode next) {
            Objects.requireNonNull(SingleLinkedList.this);
            super();
            this.next = next;
        }

        public ListNode(int value) {
            Objects.requireNonNull(SingleLinkedList.this);
            super();
            this.val = value;
        }

        public ListNode(int value, ListNode next) {
            Objects.requireNonNull(SingleLinkedList.this);
            super();
            this.val = value;
            this.next = next;
        }

        ListNode() {
            Objects.requireNonNull(SingleLinkedList.this);
            super();
        }
    }
}
