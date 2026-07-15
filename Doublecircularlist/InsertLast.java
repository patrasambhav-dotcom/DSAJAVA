import java.util.*;
class Node
{
	int data;
	Node next;
	Node prev;
}
class SL
{
	static Node head; //this means SL has a Node
	static void create()
	{
		Scanner sc=new Scanner(System.in);
		Node  cur=null, ptr=null;
			char ch='y';
			int c=0;
			while(ch=='y')
			{
				c=c+1;
				cur=new Node();
				System.out.println("enter node"+c+" data:");
				cur.prev=cur;
				cur.data=sc.nextInt();
				cur.next=cur;
				if(head==null)
				{
					head=cur;
				}
				else{
					ptr.next=cur;
					cur.next=head;
					cur.prev=ptr;
					head.prev=cur;
				}
				ptr=cur;
				System.out.println("Do you want to create next, if yes then press y");
				ch=sc.next().charAt(0);
			}
	}
	static void insertEnd(int ele){
		Node cur=new Node();
		cur.data=ele;
	
		if(head==null)
		{
			cur.next=cur;
			cur.prev=cur;
			head=cur;
			return ;
		}
		Node ptr=head.prev;

		ptr.next=cur;
		cur.prev=ptr;

		cur.next=head;
		head.prev=cur;
		
		System.out.println(ele+" data inserted at the end!");

	}
	static void dispFor()
	{
		if(head==null)
		{
			System.out.println("no elements");
			return;
		}
		System.out.println("elements are: ");
		Node ptr=head;
		do
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}while(ptr!=head);
	}
	static void dispBack()
	{
		if(head==null)
		{
			System.out.println("no elements");
			return;
		}
		System.out.println("elements are: ");
		Node ptr=head.prev;
		do
		{
			System.out.println(ptr.data);
			ptr=ptr.prev;
		}while(ptr!=head.prev);
	}
}
class InsertLast
{
	public static void main(String args[])
	{
		SL.create();
		SL.dispFor();
		SL.dispBack();
		SL.insertEnd(7);
		SL.dispFor();
		SL.dispBack();


		
		

	}
}