import java.util.*;

class Node
{
    int data;
    Node next;
}

class CL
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

            // first node
            if(head == null)
            {
                head = cur;
                cur.next = head;
            }
            else
            {
                ptr.next = cur;
                cur.next = head;   // last node points to head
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
        if(head.next == head)
        {
            System.out.println("Deleted element = " + head.data);
            head = null;
            return;
        }

        Node ptr = head;

        // move to second last node
        while(ptr.next.next != head)
        {
            ptr = ptr.next;
        }

        System.out.println("Deleted element = " + ptr.next.data);

        // second last node points to head
        ptr.next = head;
    }

    static void disp()
    {
        if(head == null)
        {
            System.out.println("No elements present");
            return;
        }

        System.out.println("Elements are:");

        Node ptr = head;

        do
        {
            System.out.println(ptr.data);
            ptr = ptr.next;

        }while(ptr != head);
    }
}

class DeleteLast
{
    public static void main(String args[])
    {
        CL.create();

        CL.disp();

        CL.deleteEnd();

        System.out.println("\nAfter deletion:\n");

        CL.disp();

        CL.deleteEnd();

        System.out.println("\nAfter second deletion:\n");

        CL.disp();
    }
}