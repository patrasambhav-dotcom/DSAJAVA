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
	static void create1()
	{
		Scanner sc=new Scanner(System.in);
		Node cur=null,ptr=null;
		int c=0;
		char ch='y';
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
				cur.next=head;
				cur.prev=ptr;
				head.prev=cur;
			}
			ptr=cur;
			System.out.println("Do you want to contiune if yes enter'y'else enter 'n' ");
			ch=sc.next().charAt(0);
		}
	}
	static void inesrtbeg(int beg)
	{
		Node cur=new Node();
		cur.data=beg;

		if(head==null)
		{
			cur.next=cur;
			cur.prev=cur;
			head=cur;
			return;
		}
		Node ptr=head.prev;

		cur.next=head;
		cur.prev=ptr;

		head.prev=cur;
		ptr.next=cur;

		head=cur;
		System.out.println(beg+"element inserted at begining");
 	}
	static void dispFor()
	{
		if(head==null)
		 {
			System.out.println("no elements present");
			return;
		}
		System.out.println("elements in forward");
		Node ptr=head;
		do
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}while(ptr!=head);
	}
	static void dispBack()
	{
		if(head==null)
		{
			System.out.println("no elements present");
			return;
		}
		System.out.println("elements in backward");
		Node ptr=head.prev;
		do
		{
			System.out.println(ptr.data);
			ptr=ptr.prev;
		}while(ptr!=head.prev);
	}
}
class InsertBeg
{
	public static void main (String arg[])
	{
		Nodetest.create1();
		Nodetest.dispFor();
		Nodetest.dispBack();
		Nodetest.inesrtbeg(5);
		Nodetest.dispFor();
		Nodetest.dispBack();
	}
}