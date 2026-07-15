import java.util.*;
class Node1 
{
	int data;
	Node1 next;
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
			}
			ptr=cur;
			ptr.next=head;
			System.out.println("Do you want to create next,if yes enter y if no enter n");
			ch=sc.next().charAt(0);
		}
		System.out.println("elements are :");
		ptr=head;
		do
		{
			System.out.println(ptr.data);
			ptr=ptr.next;
		}
		while(ptr!=head);
	}
}