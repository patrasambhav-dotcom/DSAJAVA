import java.util.Scanner;

class Node
{
    char data;
    Node left;
    Node right;
}

class InputPreorder
{
    static Scanner sc = new Scanner(System.in);

    static Node create()
    {
        Node cur = new Node();

        cur.data = sc.next().charAt(0);

        if(cur.data == '-')
        {
            return null;
        }

        cur.left = create();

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

    static void inorder(Node ptr)
    {
        if(ptr != null)
        {
            inorder(ptr.left);

            System.out.print(ptr.data + " ");

            inorder(ptr.right);
        }
    }

    static void postorder(Node ptr)
    {
        if(ptr != null)
        {
            postorder(ptr.left);

            postorder(ptr.right);

            System.out.print(ptr.data + " ");
        }
    }

    public static void main(String args[])
    {
        System.out.println("Enter preorder data:");

        Node root = create();

        System.out.println("Preorder:");
        preorder(root);

        System.out.println("\nInorder:");
        inorder(root);

        System.out.println("\nPostorder:");
        postorder(root);
    }
}