import java.util.Scanner;

class Node
{
    char data;
    Node left;
    Node right;
}

class PREBinaryTree
{
    static Scanner sc = new Scanner(System.in);

    static Node create()
    {
        Node cur = new Node();

        System.out.println("Enter character (- for NULL):");
        cur.data = sc.next().charAt(0);

        if(cur.data == '-')
        {
            return null;
        }

        System.out.println("Enter left child of " + cur.data);
        cur.left = create();

        System.out.println("Enter right child of " + cur.data);
        cur.right = create();

        return cur;
    }

    static void preorder(Node ptr)
    {
        if(ptr != null)
        {
            System.out.print(ptr.data + " ");

            preorder(ptr.left);

            preorder(ptr.right);
        }
    }

    public static void main(String args[])
    {
        Node root = create();

        System.out.println("Preorder Traversal:");

        preorder(root);
    }
}