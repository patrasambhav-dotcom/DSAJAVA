import java.util.*;

class Node
{
    int data;
    Node next;
    Node prev;
}

class DL
{
    static Node head;

    static void create()
    {
        Scanner sc = new Scanner(System.in);

        Node cur = null, ptr = null;
        char ch = 'y';
        int c = 0;

        while(ch == 'y')
        {
            c = c + 1;
            cur = new Node();
            System.out.println("Enter node " + c + " data:");
            cur.data = sc.nextInt();
            cur.next = null;
            cur.prev = null;
            if(head == null)
            {
                head = cur;
            }
            else
            {
                ptr.next = cur;   // forward link
                cur.prev = ptr;   // backward link
            }

            ptr = cur;

            System.out.println("Do you want to create next node? press y");
            ch = sc.next().charAt(0);
        }
    }

    static void deleteEnd()
    {
        if(head == null)
        {
            System.out.println("No elements present");
            return;
        }

        // only one node
        if(head.next == null)
        {
            System.out.println("Deleted element = " + head.data);
            head = null;
            return;
        }

        Node ptr = head;

        // move to last node
        while(ptr.next != null)
        {
            ptr = ptr.next;
        }

        System.out.println("Deleted element = " + ptr.data);

        // remove last node
        ptr.prev.next = null;
    }

    static void dispForward()
    {
        System.out.println("Elements in forward direction:");
        Node ptr = head;
        while(ptr != null)
        {
            System.out.println(ptr.data);
            ptr = ptr.next;
        }
    }

    static void dispBackward()
    {
        if(head == null)
        {
            System.out.println("No elements present");
            return;
        }

        Node ptr = head;

        // move to last node
        while(ptr.next != null)
        {
            ptr = ptr.next;
        }

        System.out.println("Elements in backward direction:");

        while(ptr != null)
        {
            System.out.println(ptr.data);
            ptr = ptr.prev;
        }
    }
}

class DeleteLast
{
    public static void main(String args[])
    {
        DL.create();

        DL.dispForward();
        DL.dispBackward();

        DL.deleteEnd();

        System.out.println("\nAfter deletion:\n");

        DL.dispForward();
        DL.dispBackward();
    }
}