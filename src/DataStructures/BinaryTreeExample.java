package DataStructures;


import java.util.ArrayList;

class Node {
    int val;
    Node left, right;

    Node(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
    }

    void inorderTraversal(Node root){
        if (root == null)
            return;

        this.inorderTraversal(root.left);
        System.out.print(root.val+", ");
        this.inorderTraversal(root.right);
    }

    void preorderTraversal(Node root) {
        if (root==null)
            return;

        System.out.print(root.val+", ");
        this.preorderTraversal(root.left);
        this.preorderTraversal(root.right);
    }

    void postorderTraversal(Node root) {
        if (root == null)
            return;

        this.postorderTraversal(root.left);
        this.postorderTraversal(root.right);
        System.out.print(root.val+", ");
    }

    int heightOfTree(Node root) {
        if (root == null)
            return 0;

        int leftHeight = this.heightOfTree(root.left);
        int rightHeight = this.heightOfTree(root.right);

        int height = leftHeight>rightHeight?leftHeight+1:rightHeight+1;

        return height;
    }

    void borderTraversal(Node root) {
        // print node
        System.out.print(root.val+", ");

        // print all left nodes (from top to bottom) except leaf and root
        this.leftBorderExceptLeaf(root.left);

        // print leafs (from left to right) of left tree
        this.leafsOfLeftTree(root.left);

        // print leafs (from left to right) of right tree
        this.leafsOfRightTree(root.right);

        // print all right nodes (from bottom to top) except leaf and root
        this.rightBorderExceptLeaf(root.right);
    }

    void leftBorderExceptLeaf(Node root) {
        if (root == null)
            return;

        if (root.left == null && root.right == null)
            return;

        System.out.print(root.val+", ");
        this.leftBorderExceptLeaf(root.left);
    }

    void leafsOfLeftTree(Node root) {
        if (root == null)
            return;

        if (root.left == null && root.right == null)
            System.out.print(root.val+", ");

        this.leafsOfLeftTree(root.left);
        this.leafsOfLeftTree(root.right);
    }

    void leafsOfRightTree(Node root) {
        if (root == null)
            return;

        if (root.left == null && root.right == null)
            System.out.print(root.val+", ");

        this.leafsOfRightTree(root.left);
        this.leafsOfRightTree(root.right);
    }

    void rightBorderExceptLeaf(Node root) {
        if (root == null)
            return;

        if (root.left == null && root.right == null)
            return;

        this.rightBorderExceptLeaf(root.right);
        System.out.print(root.val+", ");
    }

    void diagonalTraversal(Node root) {
        int h = this.heightOfTree(root);

        ArrayList<ArrayList<Node>> diagonal = new ArrayList<>();

        int p = 0;
        while (h>p) {
            diagonal.add(p++, new ArrayList<>(h));
        }

        diagonal.get(0).add(0, root);

        int x = 0;
        int y = 0;
        while (true) {
//            System.out.print("\n"+x+" Row => ");
            while(true) {
                if (diagonal.get(x).size() < y+1) {
                    x = h;
                    break;
                }

                Node currNode = diagonal.get(x).get(y);

                if (currNode == null && diagonal.get(x).size() > y+1) {
                    y++;
                    continue;
                }

                System.out.print(currNode.val+", ");
                if (currNode.left != null) {
                    diagonal.get(x+1).add(currNode.left);
                }

                if (currNode.right == null && diagonal.get(x).size() <= y+1) {
                    break;
                }
                else if (currNode.right != null){
                    diagonal.get(x).add(y+1, currNode.right);
                }
                y++;
            }
            y = 0;
            x++;

            if (x >= h)
                break;
        }


    }
}

public class BinaryTreeExample {
    public static void main(String[] args) {

        Node binaryTree = new Node(1);
        binaryTree.left = new Node(2);
        binaryTree.right = new Node(3);
        binaryTree.left.left = new Node(4);
        binaryTree.left.right = new Node(5);
        binaryTree.left.left.left = new Node(40);
        binaryTree.left.left.left.left = new Node(20);
        binaryTree.left.left.left.left.left = new Node(19);
        binaryTree.right.left = new Node(6);
        binaryTree.right.right = new Node(7);
        binaryTree.right.right.right = new Node(8);
        binaryTree.right.right.right.right = new Node(9);
        binaryTree.right.right.right.right.right = new Node(90);
        binaryTree.right.right.right.right.right.left = new Node(29);

        System.out.println("Inorder Traversal");
        binaryTree.inorderTraversal(binaryTree);

        System.out.println("\n\nPreorder Traversal");
        binaryTree.preorderTraversal(binaryTree);

        System.out.println("\n\nPostorder Traversal");
        binaryTree.postorderTraversal(binaryTree);

        System.out.println("\n\nLevel Order Traversal");
        ArrayList<Node> arr = new ArrayList<>();
        arr.add(binaryTree);
        int currNodeIndex = 0;
        while(currNodeIndex<arr.size()) {
            Node currNode = arr.get(currNodeIndex);
            if (currNode == null) {
                currNodeIndex++;
                continue;
            }

            System.out.print(currNode.val+", ");
            arr.add(currNode.left);
            arr.add(currNode.right);
            currNodeIndex++;
        }

        System.out.print("\n\nHeight of Tree => "+binaryTree.heightOfTree(binaryTree));

        System.out.println("\n\nBorder Traversal");
        binaryTree.borderTraversal(binaryTree);

        System.out.println("\n\nDiagonal Traversal");
        binaryTree.diagonalTraversal(binaryTree);
    }
}
