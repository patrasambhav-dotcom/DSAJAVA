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

    static void insertEnd(int ele)
    {
        Node cur = new Node();

        cur.data = ele;
        cur.next = null;
        cur.prev = null;

        // if list empty
        if(head == null)
        {
            head = cur;
            return;
        }

        Node ptr = head;

        // move to last node
        while(ptr.next != null)
        {
            ptr = ptr.next;
        }

        // connect last node with new node
        ptr.next = cur;
        cur.prev = ptr;

        System.out.println(ele + " inserted at the end!");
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

class InsertEnd
{
    public static void main(String args[])
    {
        DL.create();

        DL.dispForward();
        DL.dispBackward();

        DL.insertEnd(7);

        System.out.println("\nAfter insertion:\n");

        DL.dispForward();
        DL.dispBackward();
    }
}