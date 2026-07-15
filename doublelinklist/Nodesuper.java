import java.util.*;
class Node1 
{
	int data;
	Node1 next;
	Node1 prev;
}
class Nodesuper 
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		Node1 head=null,cur=null,ptr=null;
		char ch='y';
		int c=0;
		while(ch=='y')
		{
			c=c+1;
			cur=new Node1();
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
				cur.prev=ptr;
			}
			ptr=cur;
			System.out.println("Do you want to create next,if yes enter y if no enter n");
			ch=sc.next().charAt(0);
		}
		System.out.println("elements are :");
		ptr=head;
		while(ptr!=null)
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}
		System.out.println("elements in backward");
		ptr=head;
		while(ptr.next!=null)
		{
			ptr=ptr.next;
		}
		while(ptr!=null)
		{
			System.out.println(ptr.data);
			ptr=ptr.prev;
		}
	}
}