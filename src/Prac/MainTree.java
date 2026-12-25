class Node{
    int data;
    Node left;
    Node right;

    Node(int data){
        this.data = data;
        this.right = null;
        this.left = null;
    }
}

class Tree{
    Node root = null;

    void inOrder(Node root){
        if(root ==  null) return;
        inOrder(root.left);
        System.out.print(root.data+" ");
        inOrder(root.right);
    }

    void leafNode(Node root){
        if(root == null) return;
        if(root.left == null && root.right == null){
            System.out.print(root.data+" ");
        }
        leafNode(root.left);
        leafNode(root.right);
    }

}
public class MainTree {
    public static void main(String args[]){
        Tree t = new Tree();
        t.root = new Node(10);
        t.root.left = new Node(5);
        t.root.right = new Node(15);
        t.root.left.left = new Node(4);
        t.root.left.right = new Node(7);
        t.root.right.left = new Node(12);
        t.root.right.right = new Node(25);
        t.root.left.right.left = new Node(6);
        t.root.left.right.right = new Node(8);
        t.root.left.left.left = new Node(2);
        t.root.right.left.left = new Node(9);
        t.root.right.left.right = new Node(13);
        t.root.left.left.right = new Node(1);
        t.root.right.right.left = new Node(45);
        t.root.right.right.right = new Node(57);
        t.inOrder(t.root);
        System.out.println();
        t.leafNode(t.root);
    }

}
