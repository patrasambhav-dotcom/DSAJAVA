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

    static void insertEnd(int ele)
    {
        Node cur = new Node();

        cur.data = ele;

        // empty list
        if(head == null)
        {
            head = cur;
            cur.next = head;
            return;
        }

        Node ptr = head;

        // move to last node
        while(ptr.next != head)
        {
            ptr = ptr.next;
        }

        // connect last node to new node
        ptr.next = cur;

        // new node points to head
        cur.next = head;

        System.out.println(ele + " inserted at the end!");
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

class InsertEnd
{
    public static void main(String args[])
    {
        CL.create();

        CL.disp();

        CL.insertEnd(7);

        System.out.println("\nAfter insertion:\n");

        CL.disp();
    }
}