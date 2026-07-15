import java.util.Scanner;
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
		Node cur=null,ptr=null;
		char ch='y';
		int c=0;
		while(ch=='y')
		{
			c++;
			cur=new Node();
			System.out.println("enter node"+c+"data");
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
			System.out.println("y or n");
			ch=sc.next().charAt(0);

		}

	}
	static void sum_node()
	{
		int sum=0;
		if(head==null)
		{
			System.out.println("no elements present");
			return;
		}
		Node ptr=head;
		while(ptr!=null)
		{
			sum=sum+ptr.data;
			ptr=ptr.next;
		}
		System.out.println("Sum of elements are"+sum);
	}
	static void disp()
	{
		System.out.println("elements are");
		Node ptr=head;
		while(ptr!=null)
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}
	}
}
class SumNode
{
	public static void main(String args[])
	{
		SL.create();
		SL.disp();
		SL.sum_node();
	}
}