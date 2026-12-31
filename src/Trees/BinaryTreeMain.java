package Trees;

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

;


public class BinaryTreeMain {
    public BinaryTreeMain() {
        super();
    }

    static void main() {
        AVL avl = new AVL();

        BinaryTree tree=new BinaryTree();

        int[] nums = new int[]{5, 3, 6, 2, 4, 1};
        BinaryTree.TreeNode node=new BinaryTree.TreeNode(5);
       tree.insert();
        System.out.println(tree.isValidBSTMethod());



    }
}

