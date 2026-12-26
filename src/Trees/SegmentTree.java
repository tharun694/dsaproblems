package Trees;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//



public class SegmentTree {
    private Node root;

    static void main() {
        int[] arr = new int[]{2, 3, 6, 5};
        SegmentTree tree = new SegmentTree(arr);
        tree.display();
    }

    SegmentTree(int[] arr) {
        super();
        this.root = this.constructTree(arr, 0, arr.length - 1);
    }

    private Node constructTree(int[] arr, int s, int e) {
        if (s == e) {
            Node leaf = new Node(s, e);
            leaf.data = arr[s];
            return leaf;
        } else {
            Node node = new Node(s, e);
            int m = (s + e) / 2;
            node.left = this.constructTree(arr, s, m);
            node.right = this.constructTree(arr, m + 1, e);
            node.data = node.left.data + node.right.data;
            return node;
        }
    }

    public void display() {
        this.display(this.root);
    }

    private void display(Node node) {
        String str = "";
        if (node.left != null) {
            str = str + "Interval=[" + node.left.startInterval + "," + node.left.endInterval + "] and data: " + node.left.data + " => ";
        } else {
            str = str + "No left child";
        }

        str = str + "Interval=[" + node.startInterval + "," + node.endInterval + "] and data: " + node.data + " <= ";
        if (node.right != null) {
            str = str + "Interval=[" + node.right.startInterval + "," + node.right.endInterval + "] and data: " + node.right.data;
        } else {
            str = str + "No right child";
        }

        System.out.println(str + "\n");
        if (node.left != null) {
            this.display(node.left);
        }

        if (node.right != null) {
            this.display(node.right);
        }

    }

    public int query(int qsi, int qei) {
        return this.query(this.root, qsi, qei);
    }

    private int query(Node node, int qsi, int qei) {
        if (node.startInterval >= qsi && node.endInterval <= qei) {
            return node.data;
        } else {
            return node.startInterval <= qei && node.endInterval >= qsi ? this.query(node.left, qsi, qei) + this.query(node.right, qsi, qei) : 0;
        }
    }

    public void update(int index, int value) {
        this.root.data = this.update(this.root, index, value);
    }

    private int update(Node node, int index, int value) {
        if (index >= node.startInterval && index <= node.endInterval) {
            if (index == node.startInterval && index == node.endInterval) {
                node.data = value;
                return node.data;
            } else {
                int leftAns = this.update(node.left, index, value);
                int rightAns = this.update(node.right, index, value);
                node.data = leftAns + rightAns;
                return node.data;
            }
        } else {
            return node.data;
        }
    }

    private static class Node {
        int startInterval;
        int endInterval;
        Node left;
        Node right;
        int data;

        Node(int data) {
            super();
            this.data = data;
        }

        Node(int startInterval, int endInterval) {
            super();
            this.startInterval = startInterval;
            this.endInterval = endInterval;
        }
    }
}
