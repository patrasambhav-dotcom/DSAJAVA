import java.util.*;
class Node 
{
	int data;
	Node next;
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
			System.out.println("Do you want to create next enter 'y' otherwise eneter 'n'");
			ch=sc.next().charAt(0);
		}
	}
	static void disp()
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
}
class Nodesuperstatic 
{
	public static void main(String arg[])
	{
		Nodetest.create();
		Nodetest.disp();
	}
}