package Trees;





import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class BinaryTree {
    private TreeNode root;

    public BinaryTree() {
        super();
    }

    public void insert() {
        System.out.println(" Enter the root node");
        Scanner scan = new Scanner(System.in);
        int val = scan.nextInt();
        this.root = new TreeNode(val);
        this.populate(scan, this.root);
        this.isSymmetric(this.root);

    }

    void populate(Scanner scan, TreeNode treeNode) {
        System.out.println(" Do you want insert the left  of ? " + treeNode.val);
        boolean left = scan.nextBoolean();
        if (left) {
            System.out.println(" Do you want insert the left value of ? " + treeNode.val);
            int value = scan.nextInt();
            treeNode.left = new TreeNode(value);
            this.populate(scan, treeNode.left);
        }

        System.out.println(" Do you want insert the right  of ? " + treeNode.val);
        boolean right = scan.nextBoolean();
        if (right) {
            System.out.println("Do you want insert the right value of ? " + treeNode.val);
            int value = scan.nextInt();
            treeNode.right = new TreeNode(value);
            this.populate(scan, treeNode.right);
        }

    }

    public void display() {
        this.display(this.root, " ");
    }

    public void display(TreeNode treeNode, String indent) {
        if (treeNode != null) {
            System.out.println(indent + treeNode.val);
            this.display(treeNode.left, indent + "\t");
            this.display(treeNode.right, indent + "\t");
        }
    }

public int displaysum(){
    return sum(this.root);
}

public int sum(TreeNode node){
return helperDFS(node,0);
}
private int helperDFS(TreeNode node,int sum){
        if(node==null){
            return 0;
        }
        sum+= node.val;
        if(node.left == null && node.right == null){
            return sum;
        }
        sum*=10;
        int left=helperDFS(node.left,sum);
        int right=helperDFS(node.right,sum);
        return left+right;
}

public boolean displaybfs(){
     return bfs(this.root);
}

public  boolean bfs(TreeNode node) {
    if (node == null) {
        return false;
    }
    Queue<TreeNode> queue = new LinkedList<>();
    queue.add(node);
    int level = 0;
    while (!queue.isEmpty()) {
        int prev = 0;
        int size = queue.size();
        for (int i = 0; i < size; i++) {
            TreeNode curr = queue.poll();
            if (level % 2 == 0) {
                if (curr.val % 2 == 0 || prev != 0 && prev >= curr.val) {
                    return false;
                }
            } else {
                if (curr.val % 2 != 0 || prev != 0 && prev <= curr.val) {
                    return false;
                }
            }
            prev = curr.val;
            if (curr.left != null) {
                queue.add(curr.left);
            }
            if (curr.right != null) {
                queue.add(curr.right);
            }
        }
        level++;
    }
    return true;
}
    public List<List<Integer>> dfs(int target){
       return pathSum(root,target);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans=new ArrayList<>();
                helper(root,targetSum,new ArrayList<>(),ans,targetSum);
                return ans;
    }

    private void helper(TreeNode node, int targetSum,ArrayList<Integer>list,
                                       List<List<Integer>> alllist,int currentSum) {
        if (node==null){
            return;
        }
        currentSum-= node.val;
        if(currentSum<0){
            return;
        }
        if (currentSum==0){
            if(node.left==null && node.right==null){
                alllist.add(list);
            }
        }
        list.add(node.val);
        helper(node.left,targetSum,list,alllist,currentSum);
        helper(node.right,targetSum,list,alllist,currentSum);
        list.remove(list.size()-1);
    }

    public  int isValidBSTMethod(){
       return isValidBSTSubtree(this.root);
    }
    public boolean isValidBST(TreeNode root){
         return helperBST(root,Integer.MIN_VALUE,Integer.MAX_VALUE);
    }

    private boolean helperBST(TreeNode root, long min,long max) {
        if (root==null){
            return true;
        }
        if(root.val<min ||root.val>max){
            return false;
        }
        return helperBST(root.left,min,root.val)
                && helperBST(root.right,root.val,max);
    }
    public int isValidBSTSubtree(TreeNode root){
        return helperBSTSubtree(root,Integer.MIN_VALUE,Integer.MAX_VALUE,1);
    }

    private int helperBSTSubtree(TreeNode root, long min,long max,int count) {

        if (root==null){
            return count;
        }
        if(root.val>min && root.val<max){
            count++;
        }else{
            if(count>1){
                count--;
            }
        }
       int left= helperBSTSubtree(root.left,min,root.val,count);
               int right=  helperBSTSubtree(root.right,root.val,max,count);
        return left+right;
    }

    public void prettyDisplay(TreeNode treeNode, int level) {
        if (treeNode != null) {
            this.prettyDisplay(treeNode.right, level + 1);
            if (level != 0) {
                for(int i = 0; i < level - 1; ++i) {
                    System.out.print("|\t\t");
                }

                System.out.println("|------->" + treeNode.val);
            } else {
                System.out.println(treeNode.val);
            }

            this.prettyDisplay(treeNode.left, level + 1);
        }
    }

    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> list = new ArrayList();
        Queue<TreeNode> queue = new LinkedList();
        queue.offer(root);

        while(!queue.isEmpty()) {
            int size = queue.size();

            for(int i = 0; i < size; ++i) {
                TreeNode currentnode = (TreeNode)queue.poll();
                if (i == size - 1) {
                    list.add(currentnode.val);
                }

                if (currentnode.left != null) {
                    queue.offer(currentnode.left);
                }

                if (currentnode.right != null) {
                    queue.offer(currentnode.right);
                }
            }
        }

        return list;
    }

    public boolean isSymmetric(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList();
        queue.add(root.left);
        queue.add(root.right);

        while(!queue.isEmpty()) {
            TreeNode left = (TreeNode)queue.poll();
            TreeNode right = (TreeNode)queue.poll();
            if (left != null || right != null) {
                if (left == null || right == null) {
                    return false;
                }

                if (left.val != right.val) {
                    return false;
                }

                queue.add(left.left);
                queue.add(right.right);
                queue.add(left.right);
                queue.add(right.left);
            }
        }

        return true;
    }

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            super();
            this.val = val;
        }

        TreeNode() {
            super();
        }
    }
}

