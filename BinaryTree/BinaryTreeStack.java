import java.util.Scanner;

class Node
{
    int data;
    Node left, right;

    Node(int data)
    {
        this.data = data;
        left = right = null;
    }
}

// Stack for Node objects
class Stack
{
    Node arr[] = new Node[20];
    int top = -1;

    void push(Node x)
    {
        arr[++top] = x;
    }

    Node pop()
    {
        return arr[top--];
    }

    boolean isEmpty()
    {
        return top == -1;
    }
}

public class BinaryTreeStack
{
    static Scanner sc = new Scanner(System.in);

    // Create Binary Tree
    static Node createTree()
    {
        System.out.print("Enter node value (-1 for NULL): ");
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

    // Iterative Inorder Traversal
    static void inOrder(Node root)
    {
        Stack s = new Stack();
        Node current = root;

        while (current != null || !s.isEmpty())
        {
            // Push all left nodes
            while (current != null)
            {
                s.push(current);
                current = current.left;
            }

            // Pop and print
            current = s.pop();
            System.out.print(current.data + " ");

            // Visit right subtree
            current = current.right;
        }
    }

    // Recursive Preorder
    static void preOrder(Node root)
    {
        if (root == null)
            return;

        System.out.print(root.data + " ");
        preOrder(root.left);
        preOrder(root.right);
    }

    // Recursive Postorder
    static void postOrder(Node root)
    {
        if (root == null)
            return;

        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.data + " ");
    }

    public static void main(String[] args)
    {
        System.out.println("Create Binary Tree");
        Node root = createTree();

        System.out.print("\nInorder (Iterative) : ");
        inOrder(root);

        System.out.print("\nPreorder           : ");
        preOrder(root);

        System.out.print("\nPostorder          : ");
        postOrder(root);

        System.out.println();
    }
}