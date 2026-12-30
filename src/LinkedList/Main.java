//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package LinkedList;

class Main {
    Main() {
        super();
    }

    public static void main(String[] args) {
        SingleLinkedList ll = new SingleLinkedList();
        SingleLinkedList l2 = new SingleLinkedList();
        ll.insertion1(9);
        ll.insertion1(9);
        ll.insertion1(9);
        ll.insertion1(9);
        ll.insertion1(9);
        ll.insertion1(9);
        ll.insertion1(9);
        l2.insertion1(9);
        l2.insertion1(9);
        l2.insertion1(9);
        ll.addTwoNumbers(ll.head, l2.head);
        ll.display();
    }
}
