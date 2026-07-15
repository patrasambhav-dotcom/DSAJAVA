import java.util.*;
class Node 
{
	int data;
	Node next;
	Node prev;
}
class Nodetest
{
	static Node head;
	static void create()
	{
		Scanner sc=new Scanner(System.in);
		Node cur=null,ptr=null;
		char ch='y';
		int c=0;
		while(ch=='y')
		{
			c=c+1;  
			cur=new Node();
			System.out.println("enter node "+c+" data");
			cur.prev=cur;
			cur.data=sc.nextInt();
			cur.next=cur;
			if(head==null)
			{
				head=cur;
			}
			else 
			{
				ptr.next=cur;
				cur.prev=ptr;
				cur.next=head;
				head.prev=cur;
			}
			ptr=cur;
			System.out.println("Do you want to create next enter 'y' otherwise eneter 'n'");
			ch=sc.next().charAt(0);
		}
	}
	static void dispFor()
		{
			System.out.println("elements are");
			Node ptr=head;
			do
			{
				System.out.println(ptr.data);
				ptr=ptr.next;
			}
			while(ptr!=head);

		}
    static void dispBack()
		{
			System.out.println("elements are");
			Node ptr=head.prev;
			do
			{
				System.out.println(ptr.data);
				ptr=ptr.prev;
			}
			while(ptr!=head.prev);

		}
}
class Nodesuperstatic 
{
	public static void main(String arg[])
	{
		Nodetest.create();
		Nodetest.dispFor();
		Nodetest.dispBack();
	}
}