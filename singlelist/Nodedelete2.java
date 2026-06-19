import java.util.*;

class Node
{
    int data;
    Node next;
}

class Nodedel
{
    static Node head = null;

    static void create()
    {
        Scanner sc = new Scanner(System.in);
        Node cur = null, ptr = null;
        char ch = 'y';
        int c = 0;

        while(ch == 'y')
        {
            c++;
            cur = new Node();
            System.out.println("Enter data " + c + ":");
            cur.data = sc.nextInt();
            cur.next = null;
            if(head == null)
            {
                head = cur;
            }
            else
            {
                ptr.next = cur;
            }
            ptr = cur;

            System.out.println("Add more? y/n");
            ch = sc.next().charAt(0);
        }
    }

    
    static void deleteLast()
    {
        Node ptr = head;
        if(head.next == null)
        {
            head = null;
            return;
        }
        while(ptr.next.next != null)
        {
            ptr = ptr.next;
        }    
        ptr.next = null;
    }

    
    static void insertNew()
    {
        Scanner sc = new Scanner(System.in);

        Node cur = new Node();
        Node ptr = head;

        System.out.println("Enter new data:");
        cur.data = sc.nextInt();
        cur.next = null;        
        if(head == null)
        {
            head = cur;
            return;
        }
        while(ptr.next != null)
        {
            ptr = ptr.next;
        }

        ptr.next = cur;
    }

    
    static void display()
    {
        Node ptr = head;
        System.out.println("Final list:");
        while(ptr != null)
        {
            System.out.println(ptr.data);
            ptr = ptr.next;
        }
    }

   
}
class Nodedelete2
{
     public static void main(String args[])
    {

        Nodedel.create();
        Nodedel.deleteLast();
        Nodedel.insertNew();
        Nodedel.display();
    }
}