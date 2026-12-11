import java.util.*;
class Node
{
	int data;
	Node next;
}
class Nodesuper2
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
	     	c=c+1;
	     	cur=new Node();
	     	System.out.println("enter data "+c);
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
	     	System.out.println("if you want to contiune enter 'y' if not enter 'n'");
	     	ch=sc.next().charAt(0);

	     }
	     

	}
	static void sum_node()
	{
		int sum=0;
		if(head==null)
		{
			System.out.println("No elements are present");
			return;
		}
		Node ptr=head;
		while(ptr!=null)
		{
			sum=sum+ptr.data;
			ptr=ptr.next;
		}
		System.out.println("Sum of all elements is "+sum);

		
	}
	static void show()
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
class Nodesuperreverse
{
	public static void main(String args[])
	{
		Nodesuper2.create();
		Nodesuper2.show();
		Nodesuper2.sum_node();
		
	}
}