import java.util.*;
class Node4
{
	int data;
	Node4 next;
}
class No 
{
	static Node4 head;
	static void create()
	{
		Scanner sc=new Scanner(System.in);
		Node4 cur=null,ptr=null;
		char ch='y';
		int c=0;
		while(ch=='y')
		{
			c=c+1;
			cur=new Node4();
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
			System.out.println("if you want to contiune enter 'y' or else 'n'");
			ch=sc.next().charAt(0);

		}  
		
	}
	static void insertend(int ele)
		{
			Node4 cur=new Node4();
			cur.data=ele;
			cur.next=null;
			if(head==null)
			{
				head=cur;
				return;
			}
			Node4 ptr=head;
			while(ptr.next!=null)
			{
				ptr=ptr.next;
			}
			ptr.next=cur;
			System.out.println(ele+"data inserted in last");

		}
		static void disp()
		{
			System.out.println("elements are :");
			Node4 ptr=head;
			while(ptr!=null)
			{
				System.out.println(ptr.data);
				ptr=ptr.next;
			}
		}
}
class Nodelast
{
	public static void main(String args[])
	{
		No.create();
		No.disp();
		No.insertend(30);
		No.disp();

	}
} 