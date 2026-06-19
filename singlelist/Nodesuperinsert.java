import java.util.*;
class Node2
{
	int data;
	Node2 next;
}
class Nodetest
{
	static Node2 head;
	static void create1()
	{
		Scanner sc=new Scanner(System.in);
		Node2 cur=null,ptr=null;
		int c=0;
		char ch='y';
		while(ch=='y')
		{
			c=c+1;
			cur=new Node2();
			System.out.println("enter node "+c+" data");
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
			System.out.println("Do you want to contiune if yes enter'y'else enter 'n' ");
			ch=sc.next().charAt(0);
		}
	}
	static void inesrtbeg(int beg)
	{
		Node2 cur=new Node2();
		cur.data=beg;
		cur.next=head;
		head=cur;
		System.out.println(beg+"element inserted at begining");
	}
	static void disp()
	{
		System.out.println("elements are");
		Node2 ptr=head;
		while(ptr!=null)
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}
	}
}
class Nodesuperinsert
{
	public static void main (String arg[])
	{
		Nodetest.create1();
		Nodetest.disp();
		Nodetest.inesrtbeg(5);
		Nodetest.disp();
	}
}