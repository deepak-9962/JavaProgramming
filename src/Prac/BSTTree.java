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
public class BSTTree {
    Tree t = new Tree();
    t.inst
}
