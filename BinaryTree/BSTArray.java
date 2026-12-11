class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class BSTArray {

    // Insert a node
    static Node insert(Node root, int value) {
        if (root == null) {
            return new Node(value);
        }

        if (value < root.data) {
            root.left = insert(root.left, value);
        } else if (value > root.data) {
            root.right = insert(root.right, value);
        }

        return root;
    }

    // Inorder Traversal
    static void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {

        // Direct array initialization
        int arr[] = {50, 30, 70, 20, 40, 60, 80};

        Node root = null;

        // Insert array elements into BST
        for (int value : arr) {
            root = insert(root, value);
        }

        System.out.println("Inorder Traversal:");
        inorder(root);
    }
}