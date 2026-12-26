package Trees;




import java.util.Objects;

public class AVL {
    private TreeNode root;

    static void main() {
        AVL tree = new AVL();
        int[] nums = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        for(int i = 0; i < nums.length; ++i) {
            tree.populateSorted(nums);
        }

        tree.display();
    }

    public AVL() {
        super();
    }

    int height() {
        return this.height(this.root);
    }

    int height(TreeNode treeNode) {
        return treeNode == null ? -1 : treeNode.height;
    }

    boolean isEmpty() {
        return this.root == null;
    }

    void insert(int val) {
        this.root = this.insert(val, this.root);
    }

    TreeNode insert(int val, TreeNode treeNode) {
        if (treeNode == null) {
            treeNode = new TreeNode(val);
            return treeNode;
        } else {
            if (val < treeNode.val) {
                treeNode.left = this.insert(val, treeNode.left);
            }

            if (val > treeNode.val) {
                treeNode.right = this.insert(val, treeNode.right);
            }

            treeNode.height = Math.max(this.height(treeNode.left), this.height(treeNode.right)) + 1;
            return this.rotate(treeNode);
        }
    }

    TreeNode rotate(TreeNode treeNode) {
        if (this.height(treeNode.left) - this.height(treeNode.right) > 1) {
            if (this.height(treeNode.left.left) - this.height(treeNode.left.right) > 0) {
                return this.rightRotate(treeNode);
            }

            if (this.height(treeNode.left.left) - this.height(treeNode.left.right) < 0) {
                treeNode.left = this.leftRotate(treeNode.left);
                return this.rightRotate(treeNode);
            }
        }

        if (this.height(treeNode.left) - this.height(treeNode.right) < -1) {
            if (this.height(treeNode.right.left) - this.height(treeNode.right.right) < 0) {
                return this.leftRotate(treeNode);
            }

            if (this.height(treeNode.right.left) - this.height(treeNode.right.right) > 0) {
                treeNode.right = this.rightRotate(treeNode.right);
                return this.leftRotate(treeNode);
            }
        }

        return treeNode;
    }

    private TreeNode rightRotate(TreeNode p) {
        TreeNode c = p.left;
        TreeNode t = c.right;
        c.right = p;
        p.left = t;
        p.height = Math.max(this.height(p.left), this.height(p.right) + 1);
        c.height = Math.max(this.height(c.left), this.height(c.left) + 1);
        return c;
    }

    private TreeNode leftRotate(TreeNode c) {
        TreeNode p = c.right;
        TreeNode t = p.left;
        p.left = c;
        c.right = t;
        p.height = Math.max(this.height(p.left), this.height(p.right) + 1);
        c.height = Math.max(this.height(c.left), this.height(c.right) + 1);
        return p;
    }

    void populate(int[] nums) {
        for(int i = 0; i < nums.length; ++i) {
            this.insert(nums[i]);
        }

    }

    void populateSorted(int[] nums) {
        this.SortedArrayTree(nums, 0, nums.length);
    }

    public void SortedArrayTree(int[] nums, int s, int e) {
        if (s < e) {
            int mid = (s + e) / 2;
            this.insert(nums[mid]);
            this.SortedArrayTree(nums, s, mid);
            this.SortedArrayTree(nums, mid + 1, e);
        }
    }

    boolean balanced() {
        return this.balanced(this.root);
    }

    private boolean balanced(TreeNode treeNode) {
        if (treeNode == null) {
            return true;
        } else {
            return Math.abs(this.height(treeNode.left) - this.height(treeNode.right)) <= 1 && this.balanced(treeNode.left) && this.balanced(treeNode.right);
        }
    }

    void display() {
        this.display(this.root, " Root Node: ");
    }

    void display(TreeNode treeNode, String details) {
        if (treeNode != null) {
            System.out.println(treeNode.val + details);
            this.display(treeNode.left, " Left child of  " + treeNode.val + " : ");
            this.display(treeNode.right, " right chid of  " + treeNode.val + " : ");
        }
    }

    void small() {
        this.kthSmallest(this.root, 3);
    }

    public int kthSmallest(TreeNode root, int k) {
        TreeNode ans = kSmall(root, k, 0);
        return ans.val;
    }

    static TreeNode kSmall(TreeNode root, int k, int count) {
        if (root == null) {
            return root;
        } else {
            TreeNode left = kSmall(root.left, k, count);
            if (left == null) {
                ++count;
                if (count == k) {
                    return root;
                } else {
                    TreeNode right = kSmall(root.right, k, count);
                    return right != null ? right : left;
                }
            } else {
                return left;
            }
        }
    }

    void preoder() {
        this.PreOder(this.root);
    }

    private void PreOder(TreeNode treeNode) {
        if (treeNode != null) {
            System.out.println(treeNode.val + " ");
            this.PreOder(treeNode.left);
            this.PreOder(treeNode.right);
        }
    }

    void inoder() {
        this.PreOder(this.root);
    }

    private void InOder(TreeNode treeNode) {
        if (treeNode != null) {
            this.PreOder(treeNode.left);
            System.out.println(treeNode.val + " ");
            this.PreOder(treeNode.right);
        }
    }

    void postoder() {
        this.PreOder(this.root);
    }

    private void PostOder(TreeNode treeNode) {
        if (treeNode != null) {
            this.PreOder(treeNode.left);
            this.PreOder(treeNode.right);
            System.out.println(treeNode.val + " ");
        }
    }

    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        int height;

        TreeNode(int val) {
            Objects.requireNonNull(AVL.this);
            super();
            this.val = val;
        }

        TreeNode() {
            Objects.requireNonNull(AVL.this);
            super();
        }

        int getVal() {
            return this.val;
        }
    }
}

