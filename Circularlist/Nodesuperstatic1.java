import java.util.*;
class Node2
{
	int data;
	Node2 next;
}
class Nodetest
{
	static Node2 head;
	static void create()
	{
		Scanner sc=new Scanner(System.in);
		Node2 cur=null,ptr=null;
		char ch='y';
		int c=0;
		while(ch=='y')
		{
			c=c+1;
			cur=new Node2();
			System.out.println("enter data"+c+":");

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
			ptr.next=head;
			System.out.println("Continue ? enter y/n");
			ch=sc.next().charAt(0);

		}
	}
	static void disp()
	{
		Node2 ptr=head;
		System.out.println("elements are :");
		System.out.println(ptr.data);
		ptr=ptr.next;
		while(ptr!=head)
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}

	}
}
class Nodesuperstatic1
{
	public static void main(String args[])
	{
		Nodetest.create();
		Nodetest.disp();

	}
}