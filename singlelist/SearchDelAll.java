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
			System.out.println("enter 'y' to contiune or else 'n' ");
			ch=sc.next().charAt(0);

		}
	}
	static int number()
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter element you want to delete from list");
		

		return sc.nextInt();
	}
	static void searchDeleall(int ele)
	{
		
		if(head==null)
		{
           System.out.println("no element present");
			return;
		}
		while(head.data==ele)
		{
			head=head.next;
		}
		Node ptr=head;
		Node temp=ptr;
		while(ptr!=null)
		{
			if(ptr.data==ele)
			{
				temp.next=ptr.next;
				ptr=temp.next;
				continue;
			}
			temp=ptr;
			ptr=ptr.next;

		}
	}
	static void disp()
	{
		if(head==null)
		{
			System.out.println("list empty");
			return;
		}
		
		System.out.println("elements in list");

		Node ptr=head;
		while(ptr!=null)
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}
	}

}
class SearchDelAll
{
	public static void main(String args[])
	{
		SL.create();
		System.out.println("\nOriginal list :");
		SL.disp();
		int ele=SL.number();
		SL.searchDeleall(ele);
		System.out.println("\nlist after deleting "+ele);
		SL.disp();

	}
}