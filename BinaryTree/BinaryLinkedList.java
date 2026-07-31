import java.util.Scanner;

class Node
{
    char data;
    Node left;
    Node right;

    Node(char data)
    {
        this.data = data;
        left = null;
        right = null;
    }
}

public class BinaryLinkedList
{
    static Scanner sc = new Scanner(System.in);

    // Create Binary Tree
    static Node createTree()
    {
        System.out.print("Enter node (- for NULL): ");
        char value = sc.next().charAt(0);

        if(value == '-')
            return null;

        Node root = new Node(value);

        System.out.println("Left child of " + value);
        root.left = createTree();

        System.out.println("Right child of " + value);
        root.right = createTree();

        return root;
    }

    // Display Node, Left and Right
    static void disp(Node root)
    {
        if(root == null)
        {
            return;
        }

        System.out.print("Node : " + root.data);

        if(root.left != null)
            System.out.print("  Left : " + root.left.data);

        if(root.right != null)
            System.out.print("  Right : " + root.right.data);

        System.out.println();

        disp(root.left);
        disp(root.right);
    }

    public static void main(String[] args)
    {
        System.out.println("Create Binary Tree");
        Node root = createTree();

        System.out.println("\nBinary Tree");
        disp(root);
    }
}