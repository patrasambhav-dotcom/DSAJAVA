import java.util.*;
class Node
{
	Node prev;
	int data;
	Node next;
}
class Nodesuper
{
	public static void main(String arg[])
	{
		Scanner sc=new Scanner(System.in);
		Node head=null,cur=null,ptr=null;
		char ch='y';
		int c=0;
		while(ch=='y')
		{
			c=c+1;
			cur=new Node();
			System.out.println("enter node"+c+"data");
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
			System.out.println("Do you want to create next,if yes enter y if no enter n");
			ch=sc.next().charAt(0);
		}
		System.out.println("elements are forward:");
		ptr=head;
		do
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}while(ptr!=head);

		System.out.println("elements are backward:");
		ptr=head.prev;
		do
		{
			System.out.println(ptr.data);
			ptr=ptr.prev;
		}while(ptr!=head.prev);
	}
}