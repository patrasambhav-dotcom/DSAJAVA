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

        int c = 0;
        char ch = 'y';

        while(ch == 'y')
        {
            c = c + 1;

            cur = new Node();

            System.out.println("Enter node " + c + " data");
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

            System.out.println("Do you want to continue? if yes enter 'y' else 'n'");
            ch = sc.next().charAt(0);
        }
    }

    static void insertBeg(int beg)
    {
        Node cur = new Node();

        cur.data = beg;

        // new node points to old head
        cur.next = head;
        cur.prev = null;

        // if list not empty
        if(head != null)
        {
            head.prev = cur;
        }

        // move head to new node
        head = cur;

        System.out.println(beg + " element inserted at beginning");
    }

    static void dispForward()
    {
        System.out.println("Elements in forward direction");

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

        System.out.println("Elements in backward direction");

        while(ptr != null)
        {
            System.out.println(ptr.data);
            ptr = ptr.prev;
        }
    }
}

class InsertBeg
{
    public static void main(String arg[])
    {
        DL.create();

        DL.dispForward();
        DL.dispBackward();

        DL.insertBeg(5);

        System.out.println("\nAfter insertion:\n");

        DL.dispForward();
        DL.dispBackward();
    }
}