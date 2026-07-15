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
		Node cur=null,ptr=null;
		char ch='y';
		int c=0;
		while(ch=='y')
			{
				c++;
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
				System.out.println("if continue enter'y'or else'n'");
				ch=sc.next().charAt(0);

			}
	}
	static void searchreplace()
	{ 
		Scanner sc=new Scanner(System.in);
		int ele,rep;
		System.out.println("enter element you want to find");
		ele=sc.nextInt();
		System.out.println("enter elemnet you want to reaplce there");
		rep=sc.nextInt();
		if(head==null)
		{
			System.out.println("there are no elements present");
		}
		Node ptr=head;
		int c=0;
		while(ptr!=null)
		{
			if(ptr.data==ele)
			{
				c++;
				ptr.data=rep;

			}
			ptr=ptr.next;
		}
		System.out.println(ele+" has been replaced by "+rep+"," +c+" times");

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
class SearchReplace
{
	public static void main(String arg[])
	{
		SL.create();
		SL.disp();
		SL.searchreplace();
		SL.disp();
	}
}