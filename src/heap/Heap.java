package heap;



import java.util.ArrayList;

public class Heap<T extends Comparable<T>> {
    private ArrayList<T> list = new ArrayList();

    public Heap() {
        super();
    }

    private void swap(int first, int second) {
        T temp = (T)(this.list.get(first));
        this.list.set(first, this.list.get(second));
        this.list.set(second, temp);
    }

    private int parent(int index) {
        return (index - 1) / 2;
    }

    private int left(int index) {
        return index * 2 + 1;
    }

    private int right(int index) {
        return index * 2 + 2;
    }

    public void insert(T value) {
        this.list.add(value);
        this.upheap(this.list.size() - 1);
    }

    private void upheap(int index) {
        if (index != 0) {
            int p = this.parent(index);
            if (((Comparable)this.list.get(index)).compareTo((Comparable)this.list.get(p)) < 0) {
                this.swap(index, p);
                this.upheap(p);
            }

        }
    }

    public T remove() throws Exception {
        if (this.list.isEmpty()) {
            throw new RuntimeException("cannot remove from empty heap");
        } else {
            T temp = (T)(this.list.get(0));
            T last = (T)(this.list.remove(this.list.size() - 1));
            if (!this.list.isEmpty()) {
                this.list.set(0, last);
                this.downheap(0);
            }

            return temp;
        }
    }

    private void downheap(int index) {
        int min = index;
        int left = this.left(index);
        int right = this.right(index);
        if (left < this.list.size() && ((Comparable)this.list.get(index)).compareTo((Comparable)this.list.get(left)) > 0) {
            min = left;
        }

        if (right < this.list.size() && ((Comparable)this.list.get(min)).compareTo((Comparable)this.list.get(right)) > 0) {
            min = right;
        }

        if (min != index) {
            this.swap(min, index);
            this.downheap(min);
        }

    }

    public ArrayList<T> heapsort() throws Exception {
        ArrayList<T> data = new ArrayList();

        while(!this.list.isEmpty()) {
            data.add(this.remove());
        }

        return data;
    }
}

