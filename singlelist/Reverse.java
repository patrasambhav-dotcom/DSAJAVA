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
			System.out.println("Do you want to create next enter 'y' otherwise eneter 'n'");
			ch=sc.next().charAt(0);
		}
	}
	static void reverse()
	{
		Node prev=null;
		Node cur=head;
		Node next=null;

		while(cur!=null)
		{
			next=cur.next;
			cur.next=prev;
			prev=cur;
			cur=next;
		}
		head=prev;

	}
	static void disp()
	{
		Node ptr=head;
		System.out.println("linked list in reverse :");
		 while(ptr!=null)
		 {
		 	System.out.println(ptr.data);
		 	ptr=ptr.next;
		 }
	}
}
class Reverse 
{
	public static void main(String args[])
	{
		SL.create();
		SL.reverse();
		SL.disp();
	}
}