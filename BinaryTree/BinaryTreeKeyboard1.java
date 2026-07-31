import java.util.Scanner;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class BinaryTreeKeyboard1 {

    static Scanner sc = new Scanner(System.in);

    // Create Tree
    static Node createTree() {

        System.out.print("Enter Node (-1 for NULL): ");
        int value = sc.nextInt();

        if (value == -1)
            return null;

        Node root = new Node(value);

        System.out.println("Left child of " + value);
        root.left = createTree();

        System.out.println("Right child of " + value);
        root.right = createTree();

        return root;
    }

    // Display Node, Left and Right
    static void display(Node root) {

        if (root == null)
            return;

        System.out.print("Node : " + root.data);

        if (root.left != null)
            System.out.print("  Left : " + root.left.data);

        if (root.right != null)
            System.out.print("  Right : " + root.right.data);

        System.out.println();

        display(root.left);
        display(root.right);
    }

    public static void main(String[] args) {

        System.out.println("Create Binary Tree");
        Node root = createTree();

        System.out.println("\nBinary Tree");
        display(root);
    }
}