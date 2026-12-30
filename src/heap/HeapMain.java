//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package Heap;

import heap.Heap;

public class HeapMain {
    public HeapMain() {
        super();
    }

    static void main() throws Exception {
        Heap<Integer> heap = new Heap();
        heap.insert(34);
        heap.insert(384);
        heap.insert(4);
        System.out.println(heap.remove());
    }
}
