import java.util.*;
class Node
{
    int data;
    Node next;
    Node prev;
}
class SL
{
    static Node head; //this means SL has a Node
    static void create()
    {
        Scanner sc=new Scanner(System.in);
        Node  cur=null, ptr=null;
        char ch='y';
        int c=0;
        while(ch=='y')
            {
                c=c+1;
                cur=new Node();
                System.out.println("enter node"+c+" data:");
                cur.data=sc.nextInt();
                cur.next=cur;
                cur.prev=cur;
                if(head==null)
                {
                    head=cur;
                }
                else
                {
                    cur.next=head;
                    cur.prev=ptr;
                    ptr.next=cur;
                    head.prev=cur;
                }
                ptr=cur;
                System.out.println("Do you want to create next, if yes then press y");
                ch=sc.next().charAt(0);
            }
    }
    static void deleteBeg()
    {
        
        
        if(head==null)
        {
            
            System.out.println("no elements present");
            return ;
        }
        if(head.next==null)
        {
            System.out.println("the deleted element :"+head.data);
            head=null;
            return;
        }
        Node ptr=head.prev;
        System.out.println("deleted element ="+head.data);
         head=head.next;
         head.prev=ptr;
         ptr.next=head;
    
        System.out.println("successfully deleted at the beg!");
    }

    
    static void dispFor()
    {
        System.out.println("elements in forward dir: ");
        Node ptr=head;
        do
        {
            System.out.println(ptr.data);
            ptr=ptr.next;
        }while(ptr!=head);
    }
    static void dispBack()
    {
        System.out.println("elements in backward dir: ");
        Node ptr=head.prev;
        do
        {
            System.out.println(ptr.data);
            ptr=ptr.prev;
        }while(ptr!=head.prev);
    }
}
class Deletefirst
{
    public static void main(String args[])
    {
        SL.create();
        SL.dispFor();
        SL.dispBack();
        SL.deleteBeg();
        SL.dispFor();
        SL.dispBack();


        
        

    }
}