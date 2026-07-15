import java.util.*;
class Node 
{
	int data;
	Node next;
}
class SL 
{
	static Node head;
	static void create()
	{
		Scanner sc=new Scanner(System.in);
		Node ptr=null,cur=null;
		int c=0;
		char ch='y';
		while(ch=='y')
		{
			c++;
			cur=new Node();
			System.out.println("enter Node "+c+" data");
			cur.data=sc.nextInt();
			cur.next=null;
			if(head==null)
			{
				head=cur;
			}
			else 
			{
				ptr.next=cur;
			}
			ptr=cur;
			System.out.println("if continue enter'y'or else enter'n'");
			ch=sc.next().charAt(0);

		}
	}
	static int count()
	{
		int c=0;
		if(head==null)
		{
			System.out.println("no elements present");
			return 0;
		}
		Node ptr=head;
		while(ptr!=null)
		{
			ptr=ptr.next;
			c=c+1;
		}
		return c;

	}
	static void InsertAnyPos()
	{
		Scanner sc=new Scanner (System.in);
		int ele,p;
		System.out.println("enter new data");
		ele=sc.nextInt();
		System.out.println(" in which position you want to enter");
		p=sc.nextInt();
		Node cur=new Node();
		if(head==null)
		{
			System.out.println("no elemnets present");
			return;
		}
		int c=count();
		if(p<1 || p>c+1)
		{
			System.out.println("invalid !");
			return;
		}
		System.out.println("inserted element "+ele+" at position"+p);
		// Case1 insert at begining
		if(p==1)
		{
			cur.data=ele;
			cur.next=head;
			head=cur;
			return;
		}
		// CASE 2: Inserting any other node
		Node ptr=head;
		int i=1;
		while(i<(p-1) )
		{
			ptr=ptr.next;
			i++;
		}
		cur.data=ele;
		cur.next=ptr.next;
		ptr.next=cur;
	}
	static void disp()
	{
		System.out.println("linked list :");
		Node ptr=head;
		while(ptr!=null)
		{
			System.out.println(ptr.data);
			ptr=ptr.next;

		}
	}
}
class InsertAnyPosition 
{
	public static void main(String args[])
	{
		SL.create();
		SL.disp();
		SL.InsertAnyPos();
		SL.disp();
	}
}