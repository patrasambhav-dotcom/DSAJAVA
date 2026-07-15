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
        Node cur=null, ptr=null,last=null,secondlast=null;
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
                    ptr.next=cur;
                    head.prev=cur;
                    cur.prev=ptr;
                }
                ptr=cur;
                System.out.println("Do you want to create next, if yes then press y");
                ch=sc.next().charAt(0);
            }
    }
    static void deleteEnd(){
        
        
        if(head==null)
        {
            
            System.out.println("no elements present");
            return ;
        }
        Node ptr=head;
        if(head.next==head)
        {
             System.out.println("deleted element="+head.data);
             head=null;
             return;
        
        }
        Node last=head.prev;
        System.out.println("deleted element ="+last.data);
        Node secondlast=last.prev;

        secondlast.next=head;

        head.prev=secondlast;          
    }

    
    static void dispFor()
    {
        System.out.println("elements in forward dir ");
        Node ptr=head;
        do
        {
            System.out.println(ptr.data);
            ptr=ptr.next;
        }while(ptr!=head);
    }
    static void dispBack()
    {
        System.out.println("elements in backward dir ");
        Node ptr=head.prev;
        do
        {
            System.out.println(ptr.data);
            ptr=ptr.prev;
        }while(ptr!=head.prev);
    }
}
class Deletelast
{
    public static void main(String args[])
    {
        SL.create();
        SL.dispFor();
        SL.dispBack();
        SL.deleteEnd();
        SL.dispFor();
        SL.dispBack();
        

        
        

    }

 }   